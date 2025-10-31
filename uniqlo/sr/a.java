package sr;

import java.util.Objects;
import kr.f;
import kr.g;
import kr.n;
import kr.o;

/* compiled from: Schedulers.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final n f31335a;

    /* renamed from: b, reason: collision with root package name */
    public static final kr.b f31336b;

    /* renamed from: c, reason: collision with root package name */
    public static final f f31337c;

    /* renamed from: d, reason: collision with root package name */
    public static final g f31338d;

    /* compiled from: Schedulers.java */
    /* renamed from: sr.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0438a {

        /* renamed from: a, reason: collision with root package name */
        public static final kr.b f31339a = new kr.b();
    }

    /* compiled from: Schedulers.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public static final f f31340a = new f();
    }

    /* compiled from: Schedulers.java */
    /* loaded from: classes2.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public static final g f31341a = new g();
    }

    /* compiled from: Schedulers.java */
    /* loaded from: classes2.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public static final n f31342a = new n();
    }

    static {
        RuntimeException c10;
        try {
            n nVar = d.f31342a;
            Objects.requireNonNull(nVar, "Scheduler Supplier result can't be null");
            f31335a = nVar;
            try {
                kr.b bVar = C0438a.f31339a;
                Objects.requireNonNull(bVar, "Scheduler Supplier result can't be null");
                f31336b = bVar;
                try {
                    f fVar = b.f31340a;
                    Objects.requireNonNull(fVar, "Scheduler Supplier result can't be null");
                    f31337c = fVar;
                    int i10 = o.f21970c;
                    try {
                        g gVar = c.f31341a;
                        Objects.requireNonNull(gVar, "Scheduler Supplier result can't be null");
                        f31338d = gVar;
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }
}
