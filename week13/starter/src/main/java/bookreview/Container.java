package bookreview;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Container {
    private final List<Class<?>> components = new ArrayList<>();
    private final Map<Class<?>, Object> created = new HashMap<>();

    public void register(Class<?> type) {
        if (!type.isAnnotationPresent(Component.class)) {
            throw new IllegalArgumentException("Not a component: " + type.getSimpleName());
        }
        components.add(type);
    }

    public <T> T get(Class<T> type) {
        List<Class<?>> candidates = components.stream()
                .filter(type::isAssignableFrom)
                .toList();
        if (candidates.isEmpty()) {
            throw new IllegalStateException("No component for " + type.getSimpleName());
        }
        if (candidates.size() > 1) {
            throw new IllegalStateException("More than one component for " + type.getSimpleName());
        }
        Class<?> candidate = candidates.get(0);
        Object object = created.get(candidate);
        if (object == null) {
            object = create(candidate);
            created.put(candidate, object);
        }
        return type.cast(object);
    }

    private Object create(Class<?> candidate) {
        Constructor<?> constructor = candidate.getConstructors()[0];
        Class<?>[] needs = constructor.getParameterTypes();
        Object[] arguments = new Object[needs.length];
        for (int i = 0; i < needs.length; i++) {
            arguments[i] = get(needs[i]);
        }
        try {
            return constructor.newInstance(arguments);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Cannot create " + candidate.getSimpleName(), e);
        }
    }
}