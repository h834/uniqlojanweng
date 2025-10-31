package io.grpc;

import aj.t;
import io.grpc.c;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import wd.h;

/* compiled from: CallOptions.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: k, reason: collision with root package name */
    public static final b f17179k;

    /* renamed from: a, reason: collision with root package name */
    public final mp.o f17180a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f17181b;

    /* renamed from: c, reason: collision with root package name */
    public final String f17182c;

    /* renamed from: d, reason: collision with root package name */
    public final mp.a f17183d;

    /* renamed from: e, reason: collision with root package name */
    public final String f17184e;

    /* renamed from: f, reason: collision with root package name */
    public final Object[][] f17185f;

    /* renamed from: g, reason: collision with root package name */
    public final List<c.a> f17186g;
    public final Boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final Integer f17187i;

    /* renamed from: j, reason: collision with root package name */
    public final Integer f17188j;

    /* compiled from: CallOptions.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public mp.o f17189a;

        /* renamed from: b, reason: collision with root package name */
        public Executor f17190b;

        /* renamed from: c, reason: collision with root package name */
        public String f17191c;

        /* renamed from: d, reason: collision with root package name */
        public mp.a f17192d;

        /* renamed from: e, reason: collision with root package name */
        public String f17193e;

        /* renamed from: f, reason: collision with root package name */
        public Object[][] f17194f;

        /* renamed from: g, reason: collision with root package name */
        public List<c.a> f17195g;
        public Boolean h;

        /* renamed from: i, reason: collision with root package name */
        public Integer f17196i;

        /* renamed from: j, reason: collision with root package name */
        public Integer f17197j;
    }

    /* compiled from: CallOptions.java */
    /* renamed from: io.grpc.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0242b<T> {

        /* renamed from: a, reason: collision with root package name */
        public final String f17198a;

        public C0242b(String str) {
            this.f17198a = str;
        }

        public final String toString() {
            return this.f17198a;
        }
    }

    static {
        a aVar = new a();
        aVar.f17194f = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);
        aVar.f17195g = Collections.emptyList();
        f17179k = new b(aVar);
    }

    public b(a aVar) {
        this.f17180a = aVar.f17189a;
        this.f17181b = aVar.f17190b;
        this.f17182c = aVar.f17191c;
        this.f17183d = aVar.f17192d;
        this.f17184e = aVar.f17193e;
        this.f17185f = aVar.f17194f;
        this.f17186g = aVar.f17195g;
        this.h = aVar.h;
        this.f17187i = aVar.f17196i;
        this.f17188j = aVar.f17197j;
    }

    public static a b(b bVar) {
        a aVar = new a();
        aVar.f17189a = bVar.f17180a;
        aVar.f17190b = bVar.f17181b;
        aVar.f17191c = bVar.f17182c;
        aVar.f17192d = bVar.f17183d;
        aVar.f17193e = bVar.f17184e;
        aVar.f17194f = bVar.f17185f;
        aVar.f17195g = bVar.f17186g;
        aVar.h = bVar.h;
        aVar.f17196i = bVar.f17187i;
        aVar.f17197j = bVar.f17188j;
        return aVar;
    }

    public final <T> T a(C0242b<T> c0242b) {
        t.t(c0242b, "key");
        int i10 = 0;
        while (true) {
            Object[][] objArr = this.f17185f;
            if (i10 < objArr.length) {
                if (c0242b.equals(objArr[i10][0])) {
                    return (T) objArr[i10][1];
                }
                i10++;
            } else {
                return null;
            }
        }
    }

    public final <T> b c(C0242b<T> c0242b, T t7) {
        Object[][] objArr;
        int i10;
        t.t(c0242b, "key");
        t.t(t7, "value");
        a b9 = b(this);
        int i11 = 0;
        while (true) {
            objArr = this.f17185f;
            if (i11 < objArr.length) {
                if (c0242b.equals(objArr[i11][0])) {
                    break;
                }
                i11++;
            } else {
                i11 = -1;
                break;
            }
        }
        int length = objArr.length;
        if (i11 == -1) {
            i10 = 1;
        } else {
            i10 = 0;
        }
        Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, length + i10, 2);
        b9.f17194f = objArr2;
        System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        if (i11 == -1) {
            Object[][] objArr3 = b9.f17194f;
            int length2 = objArr.length;
            Object[] objArr4 = new Object[2];
            objArr4[0] = c0242b;
            objArr4[1] = t7;
            objArr3[length2] = objArr4;
        } else {
            Object[][] objArr5 = b9.f17194f;
            Object[] objArr6 = new Object[2];
            objArr6[0] = c0242b;
            objArr6[1] = t7;
            objArr5[i11] = objArr6;
        }
        return new b(b9);
    }

    public final String toString() {
        Class<?> cls;
        h.a c10 = wd.h.c(this);
        c10.b(this.f17180a, "deadline");
        c10.b(this.f17182c, "authority");
        c10.b(this.f17183d, "callCredentials");
        Executor executor = this.f17181b;
        if (executor != null) {
            cls = executor.getClass();
        } else {
            cls = null;
        }
        c10.b(cls, "executor");
        c10.b(this.f17184e, "compressorName");
        c10.b(Arrays.deepToString(this.f17185f), "customOptions");
        c10.c("waitForReady", Boolean.TRUE.equals(this.h));
        c10.b(this.f17187i, "maxInboundMessageSize");
        c10.b(this.f17188j, "maxOutboundMessageSize");
        c10.b(this.f17186g, "streamTracerFactories");
        return c10.toString();
    }
}
