package i7;

/* compiled from: StateVerifier.java */
/* loaded from: classes.dex */
public abstract class d {

    /* compiled from: StateVerifier.java */
    /* loaded from: classes.dex */
    public static class a extends d {

        /* renamed from: a, reason: collision with root package name */
        public volatile boolean f16939a;

        public final void a() {
            if (!this.f16939a) {
            } else {
                throw new IllegalStateException("Already released");
            }
        }
    }
}
