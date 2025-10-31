package dt;

import org.jetbrains.annotations.NotNull;

/* compiled from: Dispatcher.kt */
/* loaded from: classes2.dex */
public final class c extends f {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final c f12363d = new c();

    public c() {
        super(k.f12371a, k.f12373c, k.f12374d, k.f12375e);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // ws.d0
    @NotNull
    public final String toString() {
        return "Dispatchers.Default";
    }
}
