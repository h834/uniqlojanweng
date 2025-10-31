package com.google.protobuf;

import com.google.protobuf.m1;
import com.google.protobuf.w;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: LazyStringArrayList.java */
/* loaded from: classes2.dex */
public final class b0 extends c<String> implements c0, RandomAccess {

    /* renamed from: b, reason: collision with root package name */
    public final List<Object> f10336b;

    static {
        new b0();
    }

    public b0(ArrayList<Object> arrayList) {
        super(true);
        this.f10336b = arrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        a();
        this.f10336b.add(i10, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.protobuf.w.e
    public final w.e c(int i10) {
        if (i10 >= size()) {
            ArrayList arrayList = new ArrayList(i10);
            arrayList.addAll(this.f10336b);
            return new b0((ArrayList<Object>) arrayList);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        a();
        this.f10336b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.c0
    public final List<?> d() {
        return Collections.unmodifiableList(this.f10336b);
    }

    @Override // com.google.protobuf.c0
    public final c0 e() {
        if (this.f10337a) {
            return new k1(this);
        }
        return this;
    }

    @Override // com.google.protobuf.c0
    public final Object f(int i10) {
        return this.f10336b.get(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        String str;
        List<Object> list = this.f10336b;
        Object obj = list.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            gVar.getClass();
            Charset charset = w.f10490a;
            if (gVar.size() == 0) {
                str = "";
            } else {
                str = gVar.p(charset);
            }
            if (gVar.l()) {
                list.set(i10, str);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, w.f10490a);
            m1.b bVar = m1.f10444a;
            boolean z10 = false;
            if (m1.f10444a.c(bArr, 0, bArr.length) == 0) {
                z10 = true;
            }
            if (z10) {
                list.set(i10, str);
            }
        }
        return str;
    }

    @Override // com.google.protobuf.c0
    public final void o(g gVar) {
        a();
        this.f10336b.add(gVar);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        a();
        Object remove = this.f10336b.remove(i10);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (remove instanceof g) {
            g gVar = (g) remove;
            gVar.getClass();
            Charset charset = w.f10490a;
            if (gVar.size() == 0) {
                return "";
            }
            return gVar.p(charset);
        }
        return new String((byte[]) remove, w.f10490a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        a();
        Object obj2 = this.f10336b.set(i10, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof g) {
            g gVar = (g) obj2;
            gVar.getClass();
            Charset charset = w.f10490a;
            if (gVar.size() == 0) {
                return "";
            }
            return gVar.p(charset);
        }
        return new String((byte[]) obj2, w.f10490a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10336b.size();
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection<? extends String> collection) {
        a();
        if (collection instanceof c0) {
            collection = ((c0) collection).d();
        }
        boolean addAll = this.f10336b.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    public b0() {
        super(false);
        this.f10336b = Collections.emptyList();
    }

    public b0(int i10) {
        this((ArrayList<Object>) new ArrayList(i10));
    }
}
