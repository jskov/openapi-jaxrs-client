package dk.mada.jaxrs.model.types;

import org.jspecify.annotations.Nullable;

/**
 * Special type for handing Email type.
 * It is just a string, with validation of @Email.
 */
public final class TypeEmail implements Type {
    /** The single instance of this object. */
    @Nullable private static TypeEmail instance;

    private TypeEmail() {
        // empty
    }

    /** {@return the type object representing an Email} */
    public static synchronized TypeEmail get() {
        if (instance == null) {
            instance = new TypeEmail();
        }
        return instance;
    }

    @Override
    public TypeName typeName() {
        return TypeNames.STRING;
    }
}
