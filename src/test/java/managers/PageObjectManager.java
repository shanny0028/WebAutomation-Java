package managers;

import pageobjects.base.Actions;
import pageobjects.base.MobActions;

import java.util.HashMap;
import java.util.Map;

public class PageObjectManager {

    private final Actions actions;
    private final MobActions mobActions;
    private final Map<Class<?>, Object> pageCache = new HashMap<>();

    public PageObjectManager(Actions actions, MobActions mobActions) {
        this.actions = actions;
        this.mobActions = mobActions;
    }

    /**
     * Returns a cached page object instance. Pages must have a constructor
     * that accepts either Actions (web) or MobActions (mobile).
     * Adding a new page requires no changes here.
     */
    @SuppressWarnings("unchecked")
    public <T> T getPage(Class<T> pageClass) {
        return (T) pageCache.computeIfAbsent(pageClass, cls -> {
            try {
                // Try Actions (web) constructor only when actions is available
                try {
                    cls.getConstructor(Actions.class); // check constructor exists
                    if (actions != null) {
                        return cls.getConstructor(Actions.class).newInstance(actions);
                    }
                } catch (NoSuchMethodException ignored) {
                    // page is not a web page, fall through to mobile
                }

                // Try MobActions (mobile) constructor only when mobActions is available
                try {
                    cls.getConstructor(MobActions.class); // check constructor exists
                    if (mobActions != null) {
                        return cls.getConstructor(MobActions.class).newInstance(mobActions);
                    }
                } catch (NoSuchMethodException ignored) {
                    // page has no mobile constructor either
                }

                throw new RuntimeException(
                    "No suitable constructor found on " + cls.getName()
                    + " — actions=" + (actions != null ? "present" : "null")
                    + ", mobActions=" + (mobActions != null ? "present" : "null"));

            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e) {
                throw new RuntimeException("Could not create page object: " + cls.getName(), e);
            }
        });
    }

    public Actions getActions() {
        return actions;
    }

    public MobActions getMobileActions() {
        return mobActions;
    }
}
