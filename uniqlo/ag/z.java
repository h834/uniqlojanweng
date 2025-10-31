package ag;

import java.util.concurrent.Executor;
import qf.w;

/* compiled from: InAppMessageStreamManager.java */
/* loaded from: classes2.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final eq.a<String> f974a;

    /* renamed from: b, reason: collision with root package name */
    public final eq.a<String> f975b;

    /* renamed from: c, reason: collision with root package name */
    public final e f976c;

    /* renamed from: d, reason: collision with root package name */
    public final dg.a f977d;

    /* renamed from: e, reason: collision with root package name */
    public final c f978e;

    /* renamed from: f, reason: collision with root package name */
    public final s0 f979f;

    /* renamed from: g, reason: collision with root package name */
    public final t f980g;
    public final q0 h;

    /* renamed from: i, reason: collision with root package name */
    public final eg.n f981i;

    /* renamed from: j, reason: collision with root package name */
    public final b f982j;

    /* renamed from: k, reason: collision with root package name */
    public final v0 f983k;

    /* renamed from: l, reason: collision with root package name */
    public final ag.a f984l;

    /* renamed from: m, reason: collision with root package name */
    public final gg.c f985m;

    /* renamed from: n, reason: collision with root package name */
    public final h f986n;

    /* renamed from: o, reason: collision with root package name */
    @me.b
    public final Executor f987o;

    /* compiled from: InAppMessageStreamManager.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f988a;

        static {
            int[] iArr = new int[w.b.values().length];
            f988a = iArr;
            try {
                iArr[w.b.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f988a[w.b.IMAGE_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f988a[w.b.MODAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f988a[w.b.CARD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public z(eq.a<String> aVar, eq.a<String> aVar2, e eVar, dg.a aVar3, c cVar, b bVar, s0 s0Var, t tVar, q0 q0Var, eg.n nVar, v0 v0Var, gg.c cVar2, h hVar, ag.a aVar4, @me.b Executor executor) {
        this.f974a = aVar;
        this.f975b = aVar2;
        this.f976c = eVar;
        this.f977d = aVar3;
        this.f978e = cVar;
        this.f982j = bVar;
        this.f979f = s0Var;
        this.f980g = tVar;
        this.h = q0Var;
        this.f981i = nVar;
        this.f983k = v0Var;
        this.f986n = hVar;
        this.f985m = cVar2;
        this.f984l = aVar4;
        this.f987o = executor;
    }
}
