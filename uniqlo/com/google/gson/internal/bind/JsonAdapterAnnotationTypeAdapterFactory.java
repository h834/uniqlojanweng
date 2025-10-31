package com.google.gson.internal.bind;

import jh.h;
import jh.l;
import jh.q;
import jh.v;
import jh.w;
import jh.x;

/* loaded from: classes2.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements x {

    /* renamed from: a, reason: collision with root package name */
    public final lh.c f10208a;

    public JsonAdapterAnnotationTypeAdapterFactory(lh.c cVar) {
        this.f10208a = cVar;
    }

    public static w a(lh.c cVar, h hVar, oh.a aVar, kh.a aVar2) {
        q qVar;
        l lVar;
        w treeTypeAdapter;
        Object w10 = cVar.b(oh.a.get((Class) aVar2.value())).w();
        boolean nullSafe = aVar2.nullSafe();
        if (w10 instanceof w) {
            treeTypeAdapter = (w) w10;
        } else if (w10 instanceof x) {
            treeTypeAdapter = ((x) w10).b(hVar, aVar);
        } else {
            boolean z10 = w10 instanceof q;
            if (!z10 && !(w10 instanceof l)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + w10.getClass().getName() + " as a @JsonAdapter for " + aVar.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            if (z10) {
                qVar = (q) w10;
            } else {
                qVar = null;
            }
            if (w10 instanceof l) {
                lVar = (l) w10;
            } else {
                lVar = null;
            }
            treeTypeAdapter = new TreeTypeAdapter(qVar, lVar, hVar, aVar, nullSafe);
            nullSafe = false;
        }
        if (treeTypeAdapter != null && nullSafe) {
            return new v(treeTypeAdapter);
        }
        return treeTypeAdapter;
    }

    @Override // jh.x
    public final <T> w<T> b(h hVar, oh.a<T> aVar) {
        kh.a aVar2 = (kh.a) aVar.getRawType().getAnnotation(kh.a.class);
        if (aVar2 == null) {
            return null;
        }
        return a(this.f10208a, hVar, aVar, aVar2);
    }
}
