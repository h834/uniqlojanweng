package com.google.gson.internal.bind;

import a2.p;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import java.util.Properties;
import jh.h;
import jh.j;
import jh.n;
import jh.o;
import jh.w;
import jh.x;
import lh.m;

/* loaded from: classes2.dex */
public final class MapTypeAdapterFactory implements x {

    /* renamed from: a, reason: collision with root package name */
    public final lh.c f10209a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f10210b = false;

    /* loaded from: classes2.dex */
    public final class a<K, V> extends w<Map<K, V>> {

        /* renamed from: a, reason: collision with root package name */
        public final g f10211a;

        /* renamed from: b, reason: collision with root package name */
        public final g f10212b;

        /* renamed from: c, reason: collision with root package name */
        public final m<? extends Map<K, V>> f10213c;

        public a(h hVar, Type type, w<K> wVar, Type type2, w<V> wVar2, m<? extends Map<K, V>> mVar) {
            this.f10211a = new g(hVar, wVar, type);
            this.f10212b = new g(hVar, wVar2, type2);
            this.f10213c = mVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // jh.w
        public final Object a(ph.a aVar) {
            ph.b O0 = aVar.O0();
            if (O0 == ph.b.NULL) {
                aVar.K0();
                return null;
            }
            Map<K, V> w10 = this.f10213c.w();
            ph.b bVar = ph.b.BEGIN_ARRAY;
            g gVar = this.f10212b;
            g gVar2 = this.f10211a;
            if (O0 == bVar) {
                aVar.a();
                while (aVar.s0()) {
                    aVar.a();
                    Object a10 = gVar2.a(aVar);
                    if (w10.put(a10, gVar.a(aVar)) == null) {
                        aVar.d0();
                    } else {
                        throw new JsonSyntaxException(p.i("duplicate key: ", a10));
                    }
                }
                aVar.d0();
            } else {
                aVar.h();
                while (aVar.s0()) {
                    androidx.datastore.preferences.protobuf.f.f3102a.e0(aVar);
                    Object a11 = gVar2.a(aVar);
                    if (w10.put(a11, gVar.a(aVar)) != null) {
                        throw new JsonSyntaxException(p.i("duplicate key: ", a11));
                    }
                }
                aVar.e0();
            }
            return w10;
        }

        @Override // jh.w
        public final void b(ph.c cVar, Object obj) {
            String str;
            boolean z10;
            Map map = (Map) obj;
            if (map == null) {
                cVar.m0();
                return;
            }
            boolean z11 = MapTypeAdapterFactory.this.f10210b;
            g gVar = this.f10212b;
            if (!z11) {
                cVar.C();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    cVar.h0(String.valueOf(entry.getKey()));
                    gVar.b(cVar, entry.getValue());
                }
                cVar.e0();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i10 = 0;
            boolean z12 = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                K key = entry2.getKey();
                g gVar2 = this.f10211a;
                gVar2.getClass();
                try {
                    b bVar = new b();
                    gVar2.b(bVar, key);
                    ArrayList arrayList3 = bVar.u;
                    if (arrayList3.isEmpty()) {
                        jh.m mVar = bVar.f10288w;
                        arrayList.add(mVar);
                        arrayList2.add(entry2.getValue());
                        mVar.getClass();
                        if (!(mVar instanceof j) && !(mVar instanceof o)) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        z12 |= z10;
                    } else {
                        throw new IllegalStateException("Expected one JSON element but was " + arrayList3);
                    }
                } catch (IOException e10) {
                    throw new JsonIOException(e10);
                }
            }
            if (z12) {
                cVar.h();
                int size = arrayList.size();
                while (i10 < size) {
                    cVar.h();
                    TypeAdapters.f10263z.b(cVar, (jh.m) arrayList.get(i10));
                    gVar.b(cVar, arrayList2.get(i10));
                    cVar.d0();
                    i10++;
                }
                cVar.d0();
                return;
            }
            cVar.C();
            int size2 = arrayList.size();
            while (i10 < size2) {
                jh.m mVar2 = (jh.m) arrayList.get(i10);
                mVar2.getClass();
                boolean z13 = mVar2 instanceof jh.p;
                if (z13) {
                    if (z13) {
                        jh.p pVar = (jh.p) mVar2;
                        Serializable serializable = pVar.f18058a;
                        if (serializable instanceof Number) {
                            str = String.valueOf(pVar.j());
                        } else if (serializable instanceof Boolean) {
                            str = Boolean.toString(pVar.i());
                        } else if (serializable instanceof String) {
                            str = pVar.h();
                        } else {
                            throw new AssertionError();
                        }
                    } else {
                        throw new IllegalStateException("Not a JSON Primitive: " + mVar2);
                    }
                } else if (mVar2 instanceof n) {
                    str = "null";
                } else {
                    throw new AssertionError();
                }
                cVar.h0(str);
                gVar.b(cVar, arrayList2.get(i10));
                i10++;
            }
            cVar.e0();
        }
    }

    public MapTypeAdapterFactory(lh.c cVar) {
        this.f10209a = cVar;
    }

    @Override // jh.x
    public final <T> w<T> b(h hVar, oh.a<T> aVar) {
        Type[] typeArr;
        w<T> wVar;
        Type type = aVar.getType();
        Class<? super T> rawType = aVar.getRawType();
        if (!Map.class.isAssignableFrom(rawType)) {
            return null;
        }
        if (type == Properties.class) {
            typeArr = new Type[]{String.class, String.class};
        } else {
            Type f10 = lh.a.f(type, rawType, Map.class);
            if (f10 instanceof ParameterizedType) {
                typeArr = ((ParameterizedType) f10).getActualTypeArguments();
            } else {
                typeArr = new Type[]{Object.class, Object.class};
            }
        }
        Type type2 = typeArr[0];
        if (type2 != Boolean.TYPE && type2 != Boolean.class) {
            wVar = hVar.g(oh.a.get(type2));
        } else {
            wVar = TypeAdapters.f10242c;
        }
        return new a(hVar, typeArr[0], wVar, typeArr[1], hVar.g(oh.a.get(typeArr[1])), this.f10209a.b(aVar));
    }
}
