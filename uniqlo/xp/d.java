package xp;

/* compiled from: DataSubscriptionImpl.java */
/* loaded from: classes2.dex */
public final class d<T> implements c {

    /* renamed from: a, reason: collision with root package name */
    public b<T> f36359a;

    /* renamed from: b, reason: collision with root package name */
    public Object f36360b;

    /* renamed from: c, reason: collision with root package name */
    public a<T> f36361c;

    public d(b<T> bVar, Object obj, a<T> aVar) {
        this.f36359a = bVar;
        this.f36360b = obj;
        this.f36361c = aVar;
    }

    public final synchronized void a() {
        b<T> bVar = this.f36359a;
        if (bVar != null) {
            bVar.a(this.f36361c, this.f36360b);
            this.f36359a = null;
            this.f36361c = null;
            this.f36360b = null;
        }
    }
}
