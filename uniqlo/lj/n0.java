package lj;

import com.facebook.stetho.server.http.HttpStatus;
import com.facebook.stetho.websocket.CloseCodes;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ImageViewExt.kt */
/* loaded from: classes2.dex */
public final class n0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ n0[] $VALUES;
    public static final n0 BIG = new n0("BIG", 0, CloseCodes.NORMAL_CLOSURE);
    public static final n0 MIDDLE = new n0("MIDDLE", 1, 700);
    public static final n0 SMALL = new n0("SMALL", 2, HttpStatus.HTTP_INTERNAL_SERVER_ERROR);
    private final int width;

    private static final /* synthetic */ n0[] $values() {
        return new n0[]{BIG, MIDDLE, SMALL};
    }

    static {
        n0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private n0(String str, int i10, int i11) {
        this.width = i11;
    }

    @NotNull
    public static fs.a<n0> getEntries() {
        return $ENTRIES;
    }

    public static n0 valueOf(String str) {
        return (n0) Enum.valueOf(n0.class, str);
    }

    public static n0[] values() {
        return (n0[]) $VALUES.clone();
    }

    public final int getWidth() {
        return this.width;
    }
}
