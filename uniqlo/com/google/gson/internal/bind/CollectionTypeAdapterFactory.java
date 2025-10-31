package com.google.gson.internal.bind;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import jh.h;
import jh.w;
import jh.x;
import lh.m;

/* loaded from: classes2.dex */
public final class CollectionTypeAdapterFactory implements x {

    /* renamed from: a, reason: collision with root package name */
    public final lh.c f10203a;

    /* loaded from: classes2.dex */
    public static final class a<E> extends w<Collection<E>> {

        /* renamed from: a, reason: collision with root package name */
        public final g f10204a;

        /* renamed from: b, reason: collision with root package name */
        public final m<? extends Collection<E>> f10205b;

        public a(h hVar, Type type, w<E> wVar, m<? extends Collection<E>> mVar) {
            this.f10204a = new g(hVar, wVar, type);
            this.f10205b = mVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // jh.w
        public final Object a(ph.a aVar) {
            if (aVar.O0() == ph.b.NULL) {
                aVar.K0();
                return null;
            }
            Collection<E> w10 = this.f10205b.w();
            aVar.a();
            while (aVar.s0()) {
                w10.add(this.f10204a.a(aVar));
            }
            aVar.d0();
            return w10;
        }

        @Override // jh.w
        public final void b(ph.c cVar, Object obj) {
            Collection collection = (Collection) obj;
            if (collection == null) {
                cVar.m0();
                return;
            }
            cVar.h();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.f10204a.b(cVar, it.next());
            }
            cVar.d0();
        }
    }

    public CollectionTypeAdapterFactory(lh.c cVar) {
        this.f10203a = cVar;
    }

    @Override // jh.x
    public final <T> w<T> b(h hVar, oh.a<T> aVar) {
        Type type;
        Type type2 = aVar.getType();
        Class<? super T> rawType = aVar.getRawType();
        if (!Collection.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type f10 = lh.a.f(type2, rawType, Collection.class);
        if (f10 instanceof ParameterizedType) {
            type = ((ParameterizedType) f10).getActualTypeArguments()[0];
        } else {
            type = Object.class;
        }
        return new a(hVar, type, hVar.g(oh.a.get(type)), this.f10203a.b(aVar));
    }
}
