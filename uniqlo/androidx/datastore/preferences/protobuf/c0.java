package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.n1;
import androidx.datastore.preferences.protobuf.y;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: LazyStringArrayList.java */
/* loaded from: classes.dex */
public final class c0 extends c<String> implements d0, RandomAccess {

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f3090b;

    static {
        new c0(10).f3089a = false;
    }

    public c0(int i10) {
        this((ArrayList<Object>) new ArrayList(i10));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        a();
        this.f3090b.add(i10, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // androidx.datastore.preferences.protobuf.y.c
    public final y.c c(int i10) {
        if (i10 >= size()) {
            ArrayList arrayList = new ArrayList(i10);
            arrayList.addAll(this.f3090b);
            return new c0((ArrayList<Object>) arrayList);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        a();
        this.f3090b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.d0
    public final List<?> d() {
        return Collections.unmodifiableList(this.f3090b);
    }

    @Override // androidx.datastore.preferences.protobuf.d0
    public final d0 e() {
        if (this.f3089a) {
            return new l1(this);
        }
        return this;
    }

    @Override // androidx.datastore.preferences.protobuf.d0
    public final Object f(int i10) {
        return this.f3090b.get(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        String str;
        ArrayList arrayList = this.f3090b;
        Object obj = arrayList.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            hVar.getClass();
            Charset charset = y.f3241a;
            if (hVar.size() == 0) {
                str = "";
            } else {
                str = hVar.n(charset);
            }
            if (hVar.l()) {
                arrayList.set(i10, str);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, y.f3241a);
            n1.b bVar = n1.f3191a;
            boolean z10 = false;
            if (n1.f3191a.c(bArr, 0, bArr.length) == 0) {
                z10 = true;
            }
            if (z10) {
                arrayList.set(i10, str);
            }
        }
        return str;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        a();
        Object remove = this.f3090b.remove(i10);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (remove instanceof h) {
            h hVar = (h) remove;
            hVar.getClass();
            Charset charset = y.f3241a;
            if (hVar.size() == 0) {
                return "";
            }
            return hVar.n(charset);
        }
        return new String((byte[]) remove, y.f3241a);
    }

    @Override // androidx.datastore.preferences.protobuf.d0
    public final void s(h hVar) {
        a();
        this.f3090b.add(hVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        a();
        Object obj2 = this.f3090b.set(i10, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof h) {
            h hVar = (h) obj2;
            hVar.getClass();
            Charset charset = y.f3241a;
            if (hVar.size() == 0) {
                return "";
            }
            return hVar.n(charset);
        }
        return new String((byte[]) obj2, y.f3241a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3090b.size();
    }

    public c0(ArrayList<Object> arrayList) {
        this.f3090b = arrayList;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection<? extends String> collection) {
        a();
        if (collection instanceof d0) {
            collection = ((d0) collection).d();
        }
        boolean addAll = this.f3090b.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }
}
