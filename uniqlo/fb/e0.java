package fb;

import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public class e0 {

    /* renamed from: d, reason: collision with root package name */
    public static final e0 f13685d = new e0(true, null, null);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f13686a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13687b;

    /* renamed from: c, reason: collision with root package name */
    public final Throwable f13688c;

    public e0(boolean z10, String str, Exception exc) {
        this.f13686a = z10;
        this.f13687b = str;
        this.f13688c = exc;
    }

    public static e0 b(@NonNull String str) {
        return new e0(false, str, null);
    }

    public static e0 c(@NonNull String str, @NonNull Exception exc) {
        return new e0(false, str, exc);
    }

    public String a() {
        return this.f13687b;
    }
}
