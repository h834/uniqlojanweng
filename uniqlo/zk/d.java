package zk;

import h1.n;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import org.jetbrains.annotations.NotNull;
import zl.u;
import zr.z;

/* compiled from: LiveStationBannerViewModel.kt */
/* loaded from: classes2.dex */
public final class d extends rj.a {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final b f38511p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final tr.b<al.b> f38512q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final tr.b<al.a> f38513r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final n f38514s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f38515t;

    @NotNull
    public HashMap<e, u> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final tr.a<HashMap<e, u>> f38516v;

    /* compiled from: LiveStationBannerViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class a extends j implements Function1<al.b, Unit> {
        public a() {
            super(1);
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x007c  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0084  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x008d  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0096  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x009f  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00a8  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00b1  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00ba  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00c3  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00cc  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x00d2  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x00d7  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x00c8  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x00bf  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x00ad  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x00a4  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x009b  */
        /* JADX WARN: Removed duplicated region for block: B:71:0x0092  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x0087  */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Unit invoke(al.b bVar) {
            u uVar;
            String str;
            Object obj;
            long j10;
            Long l10;
            Long l11;
            String str2;
            al.d dVar;
            al.d dVar2;
            al.d dVar3;
            String str3;
            String str4;
            e eVar;
            boolean z10;
            boolean z11;
            long j11;
            int i10;
            al.b it = bVar;
            Intrinsics.checkNotNullParameter(it, "it");
            HashMap<e, u> hashMap = new HashMap<>();
            d dVar4 = d.this;
            dVar4.u = hashMap;
            e[] values = e.values();
            int length = values.length;
            int i11 = 0;
            int i12 = 0;
            while (i12 < length) {
                e eVar2 = values[i12];
                HashMap<e, u> hashMap2 = dVar4.u;
                if (it != null) {
                    List<al.c> list = it.f1193c;
                    Iterator<T> it2 = list.iterator();
                    while (true) {
                        str = null;
                        if (it2.hasNext()) {
                            obj = it2.next();
                            if (((al.c) obj).f1200g == eVar2) {
                                i10 = 1;
                            } else {
                                i10 = i11;
                            }
                            if (i10 != 0) {
                                break;
                            }
                        } else {
                            obj = null;
                            break;
                        }
                    }
                    al.c cVar = (al.c) obj;
                    if (cVar == null) {
                        cVar = (al.c) z.w(i11, list);
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    Long l12 = it.f1191a;
                    long j12 = 0;
                    if (l12 != null) {
                        j10 = l12.longValue();
                    } else {
                        j10 = 0;
                    }
                    Long l13 = it.f1192b;
                    if (j10 <= currentTimeMillis) {
                        if (l13 != null) {
                            j11 = l13.longValue();
                        } else {
                            j11 = 0;
                        }
                        if (currentTimeMillis >= j11) {
                            l10 = null;
                            if (l13 != null) {
                                j12 = l13.longValue();
                            }
                            if (j12 <= currentTimeMillis) {
                                l11 = l13;
                            } else {
                                l11 = null;
                            }
                            if (cVar == null) {
                                str2 = cVar.f1194a;
                            } else {
                                str2 = null;
                            }
                            if (cVar == null) {
                                dVar = cVar.f1195b;
                            } else {
                                dVar = null;
                            }
                            if (cVar == null) {
                                dVar2 = cVar.f1196c;
                            } else {
                                dVar2 = null;
                            }
                            if (cVar == null) {
                                dVar3 = cVar.f1197d;
                            } else {
                                dVar3 = null;
                            }
                            if (cVar == null) {
                                str3 = cVar.f1198e;
                            } else {
                                str3 = null;
                            }
                            if (cVar == null) {
                                str4 = cVar.f1199f;
                            } else {
                                str4 = null;
                            }
                            if (cVar == null) {
                                eVar = cVar.f1200g;
                            } else {
                                eVar = null;
                            }
                            if (cVar != null) {
                                str = cVar.h;
                            }
                            String str5 = str;
                            if (cVar == null) {
                                z10 = cVar.f1201i;
                            } else {
                                z10 = false;
                            }
                            uVar = new u(str2, dVar, dVar2, dVar3, l10, l11, str3, str4, eVar, str5, z10);
                            if (l12 == null && l13 != null && currentTimeMillis <= l13.longValue() && l12.longValue() <= currentTimeMillis) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            dVar4.f38515t = z11;
                        }
                    }
                    l10 = l12;
                    if (l13 != null) {
                    }
                    if (j12 <= currentTimeMillis) {
                    }
                    if (cVar == null) {
                    }
                    if (cVar == null) {
                    }
                    if (cVar == null) {
                    }
                    if (cVar == null) {
                    }
                    if (cVar == null) {
                    }
                    if (cVar == null) {
                    }
                    if (cVar == null) {
                    }
                    if (cVar != null) {
                    }
                    String str52 = str;
                    if (cVar == null) {
                    }
                    uVar = new u(str2, dVar, dVar2, dVar3, l10, l11, str3, str4, eVar, str52, z10);
                    if (l12 == null) {
                    }
                    z11 = false;
                    dVar4.f38515t = z11;
                } else {
                    uVar = new u();
                }
                hashMap2.put(eVar2, uVar);
                i12++;
                i11 = 0;
            }
            dVar4.f38512q.c(it);
            dVar4.f38516v.c(dVar4.u);
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull b liveStationUseCase) {
        super(liveStationUseCase);
        Intrinsics.checkNotNullParameter(liveStationUseCase, "liveStationUseCase");
        this.f38511p = liveStationUseCase;
        this.f38512q = androidx.activity.b.l("create(...)");
        this.f38513r = androidx.activity.b.l("create(...)");
        this.f38514s = new n(false);
        this.u = new HashMap<>();
        tr.a<HashMap<e, u>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f38516v = D;
    }

    public final void x() {
        or.a.a(or.c.h(this.f38511p.E0(), null, null, new a(), 3), this.f29715i);
    }

    public final boolean y(@NotNull e destination) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        u uVar = this.u.get(destination);
        if (uVar != null) {
            return uVar.f38946s;
        }
        return false;
    }
}
