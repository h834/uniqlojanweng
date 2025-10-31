package st;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import rt.c;
import rt.e0;
import rt.z;
import wq.j;
import wq.o;
import wq.p;

/* compiled from: RxJava3CallAdapterFactory.java */
/* loaded from: classes2.dex */
public final class g extends c.a {

    /* renamed from: a, reason: collision with root package name */
    public final o f31378a = null;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f31379b = true;

    @Override // rt.c.a
    public final rt.c a(Type type, Annotation[] annotationArr) {
        boolean z10;
        boolean z11;
        boolean z12;
        Type type2;
        boolean z13;
        boolean z14;
        String str;
        Class<?> e10 = e0.e(type);
        if (e10 == wq.b.class) {
            return new f(Void.class, this.f31378a, this.f31379b, false, true, false, false, false, true);
        }
        if (e10 == wq.e.class) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (e10 == p.class) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (e10 == wq.g.class) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (e10 != j.class && !z10 && !z11 && !z12) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            if (!z10) {
                if (!z11) {
                    if (z12) {
                        str = "Maybe";
                    } else {
                        str = "Observable";
                    }
                } else {
                    str = "Single";
                }
            } else {
                str = "Flowable";
            }
            throw new IllegalStateException(str + " return type must be parameterized as " + str + "<Foo> or " + str + "<? extends Foo>");
        }
        Type d5 = e0.d(0, (ParameterizedType) type);
        Class<?> e11 = e0.e(d5);
        if (e11 == z.class) {
            if (d5 instanceof ParameterizedType) {
                type2 = e0.d(0, (ParameterizedType) d5);
                z14 = false;
                z13 = false;
            } else {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
            }
        } else if (e11 == d.class) {
            if (d5 instanceof ParameterizedType) {
                type2 = e0.d(0, (ParameterizedType) d5);
                z14 = true;
                z13 = false;
            } else {
                throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
            }
        } else {
            type2 = d5;
            z13 = true;
            z14 = false;
        }
        return new f(type2, this.f31378a, this.f31379b, z14, z13, z10, z11, z12, false);
    }
}
