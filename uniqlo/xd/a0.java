package xd;

import java.util.NoSuchElementException;

/* compiled from: Iterators.java */
/* loaded from: classes2.dex */
public final class a0 extends z0<Object> {

    /* renamed from: a, reason: collision with root package name */
    public boolean f35334a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35335b;

    public a0(Object obj) {
        this.f35335b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f35334a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f35334a) {
            this.f35334a = true;
            return this.f35335b;
        }
        throw new NoSuchElementException();
    }
}
