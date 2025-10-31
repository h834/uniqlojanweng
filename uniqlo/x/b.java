package x;

/* compiled from: CallbackToFutureAdapter.java */
/* loaded from: classes.dex */
public final class b<T> {

    /* renamed from: a, reason: collision with root package name */
    public Object f35045a;

    /* renamed from: b, reason: collision with root package name */
    public d<T> f35046b;

    /* renamed from: c, reason: collision with root package name */
    public e<Void> f35047c = new e<>();

    /* renamed from: d, reason: collision with root package name */
    public boolean f35048d;

    public final void finalize() {
        e<Void> eVar;
        d<T> dVar = this.f35046b;
        if (dVar != null && !dVar.isDone()) {
            dVar.f35050b.p(new c("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f35045a));
        }
        if (!this.f35048d && (eVar = this.f35047c) != null) {
            eVar.o(null);
        }
    }
}
