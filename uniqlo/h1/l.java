package h1;

import h1.r;
import java.util.ArrayList;
import java.util.Collection;

/* compiled from: ObservableArrayList.java */
/* loaded from: classes.dex */
public final class l<T> extends ArrayList<T> implements r<T> {

    /* renamed from: a, reason: collision with root package name */
    public transient i f15067a = new i();

    @Override // h1.r
    public final void I(r.a aVar) {
        i iVar = this.f15067a;
        if (iVar != null) {
            iVar.g(aVar);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(T t7) {
        super.add(t7);
        i(size() - 1, 1);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends T> collection) {
        int size = size();
        boolean addAll = super.addAll(collection);
        if (addAll) {
            i(size, size() - size);
        }
        return addAll;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int size = size();
        super.clear();
        if (size != 0) {
            j(0, size);
        }
    }

    public final void i(int i10, int i11) {
        i iVar = this.f15067a;
        if (iVar != null) {
            iVar.k(this, 2, i.j(i10, i11));
        }
    }

    public final void j(int i10, int i11) {
        i iVar = this.f15067a;
        if (iVar != null) {
            iVar.k(this, 4, i.j(i10, i11));
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final T remove(int i10) {
        T t7 = (T) super.remove(i10);
        j(i10, 1);
        return t7;
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        super.removeRange(i10, i11);
        j(i10, i11 - i10);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final T set(int i10, T t7) {
        T t10 = (T) super.set(i10, t7);
        i iVar = this.f15067a;
        if (iVar != null) {
            iVar.k(this, 1, i.j(i10, 1));
        }
        return t10;
    }

    @Override // h1.r
    public final void u(r.a aVar) {
        if (this.f15067a == null) {
            this.f15067a = new i();
        }
        this.f15067a.b(aVar);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final void add(int i10, T t7) {
        super.add(i10, t7);
        i(i10, 1);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection<? extends T> collection) {
        boolean addAll = super.addAll(i10, collection);
        if (addAll) {
            i(i10, collection.size());
        }
        return addAll;
    }
}
