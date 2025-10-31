package com.google.gson.internal.bind;

import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import jh.h;
import jh.w;

/* compiled from: TypeAdapterRuntimeTypeWrapper.java */
/* loaded from: classes2.dex */
public final class g<T> extends w<T> {

    /* renamed from: a, reason: collision with root package name */
    public final h f10303a;

    /* renamed from: b, reason: collision with root package name */
    public final w<T> f10304b;

    /* renamed from: c, reason: collision with root package name */
    public final Type f10305c;

    public g(h hVar, w<T> wVar, Type type) {
        this.f10303a = hVar;
        this.f10304b = wVar;
        this.f10305c = type;
    }

    @Override // jh.w
    public final T a(ph.a aVar) {
        return this.f10304b.a(aVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0038, code lost:
    
        if ((r1 instanceof com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.a) == false) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.reflect.Type] */
    @Override // jh.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ph.c cVar, T t7) {
        Class<?> cls;
        w<T> c10;
        ?? r02 = this.f10305c;
        if (t7 != null && ((r02 instanceof Class) || (r02 instanceof TypeVariable))) {
            cls = t7.getClass();
        } else {
            cls = r02;
        }
        w<T> wVar = this.f10304b;
        if (cls != r02) {
            w<T> g4 = this.f10303a.g(oh.a.get((Type) cls));
            if (g4 instanceof ReflectiveTypeAdapterFactory.a) {
                w<T> wVar2 = wVar;
                while ((wVar2 instanceof f) && (c10 = ((f) wVar2).c()) != wVar2) {
                    wVar2 = c10;
                }
            }
            wVar = g4;
        }
        wVar.b(cVar, t7);
    }
}
