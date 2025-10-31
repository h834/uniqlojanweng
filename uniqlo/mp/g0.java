package mp;

import java.io.InputStream;
import java.util.concurrent.atomic.AtomicReferenceArray;
import wd.h;

/* compiled from: MethodDescriptor.java */
/* loaded from: classes2.dex */
public final class g0<ReqT, RespT> {

    /* renamed from: a, reason: collision with root package name */
    public final b f23487a;

    /* renamed from: b, reason: collision with root package name */
    public final String f23488b;

    /* renamed from: c, reason: collision with root package name */
    public final String f23489c;

    /* renamed from: d, reason: collision with root package name */
    public final a<ReqT> f23490d;

    /* renamed from: e, reason: collision with root package name */
    public final a<RespT> f23491e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f23492f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f23493g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f23494i;

    /* compiled from: MethodDescriptor.java */
    /* loaded from: classes2.dex */
    public interface a<T> {
        com.google.protobuf.n0 a(InputStream inputStream);

        rp.a b(Object obj);
    }

    /* compiled from: MethodDescriptor.java */
    /* loaded from: classes2.dex */
    public enum b {
        UNARY,
        CLIENT_STREAMING,
        SERVER_STREAMING,
        BIDI_STREAMING,
        UNKNOWN;

        public final boolean clientSendsOneMessage() {
            if (this != UNARY && this != SERVER_STREAMING) {
                return false;
            }
            return true;
        }

        public final boolean serverSendsOneMessage() {
            if (this != UNARY && this != CLIENT_STREAMING) {
                return false;
            }
            return true;
        }
    }

    public g0(b bVar, String str, a aVar, a aVar2, boolean z10) {
        String substring;
        new AtomicReferenceArray(2);
        aj.t.t(bVar, "type");
        this.f23487a = bVar;
        aj.t.t(str, "fullMethodName");
        this.f23488b = str;
        int lastIndexOf = str.lastIndexOf(47);
        if (lastIndexOf == -1) {
            substring = null;
        } else {
            substring = str.substring(0, lastIndexOf);
        }
        this.f23489c = substring;
        aj.t.t(aVar, "requestMarshaller");
        this.f23490d = aVar;
        aj.t.t(aVar2, "responseMarshaller");
        this.f23491e = aVar2;
        this.f23492f = null;
        this.f23493g = false;
        this.h = false;
        this.f23494i = z10;
    }

    public static String a(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        aj.t.t(str, "fullServiceName");
        sb2.append(str);
        sb2.append("/");
        aj.t.t(str2, "methodName");
        sb2.append(str2);
        return sb2.toString();
    }

    public final String toString() {
        h.a c10 = wd.h.c(this);
        c10.b(this.f23488b, "fullMethodName");
        c10.b(this.f23487a, "type");
        c10.c("idempotent", this.f23493g);
        c10.c("safe", this.h);
        c10.c("sampledToLocalTracing", this.f23494i);
        c10.b(this.f23490d, "requestMarshaller");
        c10.b(this.f23491e, "responseMarshaller");
        c10.b(this.f23492f, "schemaDescriptor");
        c10.f34180d = true;
        return c10.toString();
    }
}
