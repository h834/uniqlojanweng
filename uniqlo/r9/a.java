package r9;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FirebaseExceptions.kt */
/* loaded from: classes.dex */
public final class a {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    private final int code;
    public static final a FirebaseAuthInvalidCredentialsException = new a("FirebaseAuthInvalidCredentialsException", 0, 1);
    public static final a FirebaseAuthException = new a("FirebaseAuthException", 1, 2);
    public static final a FirebaseTooManyRequestsException = new a("FirebaseTooManyRequestsException", 2, 3);
    public static final a FirebaseApiNotAvailableException = new a("FirebaseApiNotAvailableException", 3, 4);
    public static final a Others = new a("Others", 4, 99);

    private static final /* synthetic */ a[] $values() {
        return new a[]{FirebaseAuthInvalidCredentialsException, FirebaseAuthException, FirebaseTooManyRequestsException, FirebaseApiNotAvailableException, Others};
    }

    static {
        a[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private a(String str, int i10, int i11) {
        this.code = i11;
    }

    @NotNull
    public static fs.a<a> getEntries() {
        return $ENTRIES;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }
}
