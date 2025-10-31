package xd;

import xd.b0;

/* compiled from: ImmutableMultimap.java */
/* loaded from: classes2.dex */
public final class v extends z0<Object> {

    /* renamed from: a, reason: collision with root package name */
    public final z0 f35522a;

    /* renamed from: b, reason: collision with root package name */
    public z0 f35523b = b0.a.f35339e;

    public v(w wVar) {
        this.f35522a = wVar.f35526d.values().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f35523b.hasNext() && !this.f35522a.hasNext()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f35523b.hasNext()) {
            this.f35523b = ((r) this.f35522a.next()).iterator();
        }
        return this.f35523b.next();
    }
}
