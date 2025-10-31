package com.google.gson.internal.bind;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import jh.h;
import jh.w;
import jh.x;

/* loaded from: classes2.dex */
public final class ArrayTypeAdapter<E> extends w<Object> {

    /* renamed from: c, reason: collision with root package name */
    public static final x f10200c = new x() { // from class: com.google.gson.internal.bind.ArrayTypeAdapter.1
        @Override // jh.x
        public final <T> w<T> b(h hVar, oh.a<T> aVar) {
            Type componentType;
            Type type = aVar.getType();
            boolean z10 = type instanceof GenericArrayType;
            if (!z10 && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            if (z10) {
                componentType = ((GenericArrayType) type).getGenericComponentType();
            } else {
                componentType = ((Class) type).getComponentType();
            }
            return new ArrayTypeAdapter(hVar, hVar.g(oh.a.get(componentType)), lh.a.e(componentType));
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public final Class<E> f10201a;

    /* renamed from: b, reason: collision with root package name */
    public final g f10202b;

    public ArrayTypeAdapter(h hVar, w<E> wVar, Class<E> cls) {
        this.f10202b = new g(hVar, wVar, cls);
        this.f10201a = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jh.w
    public final Object a(ph.a aVar) {
        if (aVar.O0() == ph.b.NULL) {
            aVar.K0();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.a();
        while (aVar.s0()) {
            arrayList.add(this.f10202b.a(aVar));
        }
        aVar.d0();
        int size = arrayList.size();
        Class<E> cls = this.f10201a;
        if (cls.isPrimitive()) {
            Object newInstance = Array.newInstance((Class<?>) cls, size);
            for (int i10 = 0; i10 < size; i10++) {
                Array.set(newInstance, i10, arrayList.get(i10));
            }
            return newInstance;
        }
        return arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, size));
    }

    @Override // jh.w
    public final void b(ph.c cVar, Object obj) {
        if (obj == null) {
            cVar.m0();
            return;
        }
        cVar.h();
        int length = Array.getLength(obj);
        for (int i10 = 0; i10 < length; i10++) {
            this.f10202b.b(cVar, Array.get(obj, i10));
        }
        cVar.d0();
    }
}
