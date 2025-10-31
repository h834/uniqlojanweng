package n9;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PayStatus.kt */
/* loaded from: classes.dex */
public final class j {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ j[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String text;
    public static final j ENABLE = new j("ENABLE", 0, "enable");
    public static final j UNREGISTERED = new j("UNREGISTERED", 1, "unregistered");
    public static final j BLOCKED = new j("BLOCKED", 2, "blocked");
    public static final j DISABLE = new j("DISABLE", 3, "disable");
    public static final j DE_REGISTERED = new j("DE_REGISTERED", 4, "de-registered");

    /* compiled from: PayStatus.kt */
    /* loaded from: classes.dex */
    public static final class a {
        @NotNull
        public static j a(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            for (j jVar : j.values()) {
                if (Intrinsics.a(jVar.getText(), text)) {
                    return jVar;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
    }

    /* compiled from: PayStatus.kt */
    /* loaded from: classes.dex */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24334a;

        static {
            int[] iArr = new int[j.values().length];
            try {
                iArr[j.UNREGISTERED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[j.DE_REGISTERED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f24334a = iArr;
        }
    }

    private static final /* synthetic */ j[] $values() {
        return new j[]{ENABLE, UNREGISTERED, BLOCKED, DISABLE, DE_REGISTERED};
    }

    static {
        j[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private j(String str, int i10, String str2) {
        this.text = str2;
    }

    @NotNull
    public static fs.a<j> getEntries() {
        return $ENTRIES;
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) $VALUES.clone();
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final boolean isBlocked() {
        if (this == BLOCKED) {
            return true;
        }
        return false;
    }

    public final boolean isDeRegistered() {
        if (this == DE_REGISTERED) {
            return true;
        }
        return false;
    }

    public final boolean isDisabled() {
        if (this == DISABLE) {
            return true;
        }
        return false;
    }

    public final boolean isEnabled() {
        if (this == ENABLE) {
            return true;
        }
        return false;
    }

    public final boolean isUnregistered() {
        int i10 = b.f24334a[ordinal()];
        if (i10 == 1 || i10 == 2) {
            return true;
        }
        return false;
    }

    @NotNull
    public final j moveNext(@NotNull j provision) {
        Intrinsics.checkNotNullParameter(provision, "provision");
        j jVar = UNREGISTERED;
        if (this != jVar && provision == jVar) {
            return DE_REGISTERED;
        }
        j jVar2 = DISABLE;
        if (this == jVar2) {
            return jVar2;
        }
        return provision;
    }
}
