package zk;

import a2.p;
import com.fastretailing.data.liveStation.entity.LiveStationImageER;
import com.fastretailing.data.liveStation.entity.LiveStationPromotionBannerGroup;
import com.fastretailing.data.liveStation.entity.LiveStationPromotionChildren;
import com.fastretailing.data.liveStation.entity.LiveStationResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import lj.o0;
import ms.j;
import org.jetbrains.annotations.NotNull;
import w7.x;
import zr.o;
import zr.q;
import zr.z;

/* compiled from: LiveStationBannerMapper.kt */
/* loaded from: classes2.dex */
public final class a implements x<al.b, LiveStationResult> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final k7.b f38499a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f38500b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final yr.d f38501c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final yr.d f38502d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final yr.d f38503e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final yr.d f38504f;

    /* compiled from: LiveStationBannerMapper.kt */
    /* renamed from: zk.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0549a extends j implements Function0<String> {
        public C0549a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            a.this.f38499a.f();
            return "https://";
        }
    }

    /* compiled from: LiveStationBannerMapper.kt */
    /* loaded from: classes2.dex */
    public static final class b extends j implements Function0<String> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return a.this.f38500b.getLocale();
        }
    }

    /* compiled from: LiveStationBannerMapper.kt */
    /* loaded from: classes2.dex */
    public static final class c extends j implements Function0<String> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return a.this.f38499a.d();
        }
    }

    /* compiled from: LiveStationBannerMapper.kt */
    /* loaded from: classes2.dex */
    public static final class d extends j implements Function0<String> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return a.this.f38499a.f20611b;
        }
    }

    public a(@NotNull k7.b endpoint, @NotNull w7.b apiParameter) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        this.f38499a = endpoint;
        this.f38500b = apiParameter;
        this.f38501c = yr.e.a(new C0549a());
        this.f38502d = yr.e.a(new c());
        this.f38503e = yr.e.a(new d());
        this.f38504f = yr.e.a(new b());
    }

    public static al.d d(List list) {
        LiveStationImageER liveStationImageER;
        if (list != null && (liveStationImageER = (LiveStationImageER) z.v(list)) != null) {
            String a10 = o0.a(liveStationImageER.getSrc());
            if (a10 == null) {
                a10 = "";
            }
            return new al.d(a10, liveStationImageER.getAlt());
        }
        return null;
    }

    public static e g(String destination) {
        e eVar;
        String str;
        if (destination != null) {
            e.Companion.getClass();
            Intrinsics.checkNotNullParameter(destination, "destination");
            e[] values = e.values();
            int length = values.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    eVar = values[i10];
                    str = eVar.destination;
                    if (Intrinsics.a(str, destination)) {
                        break;
                    }
                    i10++;
                } else {
                    eVar = null;
                    break;
                }
            }
            if (eVar == null) {
                eVar = e.NO_LIVE_STATION;
            }
            if (eVar != null) {
                return eVar;
            }
        }
        return e.NO_LIVE_STATION;
    }

    @Override // w7.x
    @NotNull
    public final List<al.b> b(@NotNull List<? extends LiveStationResult> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        List<? extends LiveStationResult> list = entities;
        ArrayList arrayList = new ArrayList(q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a((LiveStationResult) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        LiveStationResult entity = (LiveStationResult) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        return o.b(a(entity));
    }

    public final String e(String str) {
        StringBuilder m4;
        if (n.p(str, "/")) {
            m4 = a0.a.o(f());
        } else {
            m4 = p.m(f(), "/");
        }
        m4.append(str);
        return m4.toString();
    }

    public final String f() {
        return ((String) this.f38502d.getValue()) + "/" + ((String) this.f38503e.getValue()) + "/" + ((String) this.f38504f.getValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010c  */
    @Override // w7.x
    @NotNull
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final al.b a(@NotNull LiveStationResult entity) {
        LiveStationPromotionBannerGroup liveStationPromotionBannerGroup;
        List<LiveStationPromotionChildren> liveStationPromotionChildrenList;
        String str;
        List<LiveStationImageER> list;
        List<LiveStationImageER> list2;
        List<LiveStationImageER> list3;
        String str2;
        String str3;
        String str4;
        String str5;
        boolean z10;
        Iterator it;
        boolean a10;
        String str6;
        boolean a11;
        String e10;
        boolean z11;
        boolean z12;
        Intrinsics.checkNotNullParameter(entity, "entity");
        List<LiveStationPromotionBannerGroup> liveStationPromotionBannerGroup2 = entity.getLiveStationPromotionBannerGroup();
        if (liveStationPromotionBannerGroup2 != null && (liveStationPromotionBannerGroup = (LiveStationPromotionBannerGroup) z.v(liveStationPromotionBannerGroup2)) != null && (liveStationPromotionChildrenList = liveStationPromotionBannerGroup.getLiveStationPromotionChildrenList()) != null) {
            Long startTime = liveStationPromotionBannerGroup.getStartTime();
            Long endTime = liveStationPromotionBannerGroup.getEndTime();
            List<LiveStationPromotionChildren> list4 = liveStationPromotionChildrenList;
            ArrayList arrayList = new ArrayList(q.i(list4));
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                LiveStationPromotionChildren liveStationPromotionChildren = (LiveStationPromotionChildren) it2.next();
                String str7 = null;
                if (liveStationPromotionChildren != null) {
                    str = liveStationPromotionChildren.getPromotionText();
                } else {
                    str = null;
                }
                if (liveStationPromotionChildren != null) {
                    list = liveStationPromotionChildren.getMainImage();
                } else {
                    list = null;
                }
                al.d d5 = d(list);
                if (liveStationPromotionChildren != null) {
                    list2 = liveStationPromotionChildren.getLogo();
                } else {
                    list2 = null;
                }
                al.d d10 = d(list2);
                if (liveStationPromotionChildren != null) {
                    list3 = liveStationPromotionChildren.getIcon();
                } else {
                    list3 = null;
                }
                al.d d11 = d(list3);
                if (liveStationPromotionChildren != null) {
                    str2 = liveStationPromotionChildren.getGaCategory();
                } else {
                    str2 = null;
                }
                if (liveStationPromotionChildren != null) {
                    str3 = liveStationPromotionChildren.getGaLabel();
                } else {
                    str3 = null;
                }
                if (liveStationPromotionChildren != null) {
                    str4 = liveStationPromotionChildren.getDestination();
                } else {
                    str4 = null;
                }
                e g4 = g(str4);
                if (liveStationPromotionChildren != null) {
                    str7 = liveStationPromotionChildren.getLink();
                }
                if (str7 == null) {
                    str5 = "";
                } else {
                    str5 = str7;
                }
                if (str7 != null && str7.length() != 0) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    it = it2;
                    str6 = str7;
                } else {
                    it = it2;
                    if (Intrinsics.a(str5, "/")) {
                        a10 = true;
                    } else {
                        a10 = Intrinsics.a(str5, f());
                    }
                    if (a10) {
                        str6 = str7;
                        a11 = true;
                    } else {
                        str6 = str7;
                        a11 = Intrinsics.a(str5, f() + "/");
                    }
                    if (a11) {
                        e10 = e("/app/home");
                    } else if (!n.p(str5, (String) this.f38501c.getValue())) {
                        e10 = e(str5);
                    }
                    if (e10 == null) {
                        e10 = "";
                    }
                    if (liveStationPromotionChildren != null) {
                        Boolean display = liveStationPromotionChildren.getDisplay();
                        if (display != null) {
                            z12 = display.booleanValue();
                        } else {
                            z12 = false;
                        }
                        if (z12 && g(liveStationPromotionChildren.getDestination()) != e.NO_LIVE_STATION) {
                            z11 = true;
                            arrayList.add(new al.c(str, d5, d10, d11, str2, str3, g4, e10, z11));
                            it2 = it;
                        }
                    }
                    z11 = false;
                    arrayList.add(new al.c(str, d5, d10, d11, str2, str3, g4, e10, z11));
                    it2 = it;
                }
                e10 = str6;
                if (e10 == null) {
                }
                if (liveStationPromotionChildren != null) {
                }
                z11 = false;
                arrayList.add(new al.c(str, d5, d10, d11, str2, str3, g4, e10, z11));
                it2 = it;
            }
            return new al.b(startTime, endTime, arrayList);
        }
        return new al.b(0);
    }
}
