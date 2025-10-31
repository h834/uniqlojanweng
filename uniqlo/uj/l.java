package uj;

import an.i1;
import ar.a;
import com.fastretailing.data.setting.entity.DeliverySegment;
import dr.s;
import gk.o;
import hr.a0;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationSettingsUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class l extends gk.a implements k {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final w8.a<vj.b> f32652g;

    @NotNull
    public final tr.b<vj.b> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final tr.b<Integer> f32653i;

    /* compiled from: NotificationSettingsUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a<T> implements yq.e {
        public a() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            xq.b it = (xq.b) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            l.this.D5();
        }
    }

    /* compiled from: NotificationSettingsUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class b<T> implements yq.e {
        public b() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            o.c cVar = o.c.RETRY;
            o.a aVar = o.a.NOTIFICATION_SETTING_GET;
            l lVar = l.this;
            lVar.C5(new gk.o(it, null, aVar, new m(lVar), cVar, 2));
        }
    }

    /* compiled from: NotificationSettingsUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class c<T> implements yq.e {
        public c() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            vj.b it = (vj.b) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            l lVar = l.this;
            lVar.h.c(it);
            lVar.E5();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(@NotNull w8.a<vj.b> dataManager, @NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler, @NotNull i1 networkStateObserver) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        this.f32652g = dataManager;
        this.h = androidx.activity.b.l("create(...)");
        this.f32653i = androidx.activity.b.l("create(...)");
    }

    @Override // uj.k
    @NotNull
    public final a0 H0() {
        tr.b<Integer> bVar = this.f32653i;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // uj.k
    @NotNull
    public final a0 I4() {
        tr.b<vj.b> bVar = this.h;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // uj.k
    public final void m1() {
        xq.b d5 = new ir.q(new ir.d(new ir.e(this.f32652g.a(true).g(this.f14801b).k(this.f14800a), new a()), new b())).d(new c(), ar.a.f6230e, ar.a.f6228c);
        Intrinsics.checkNotNullExpressionValue(d5, "subscribe(...)");
        or.a.a(d5, this.f14805f);
    }

    @Override // uj.k
    public final void u2(int i10, @NotNull as.b settingList) {
        Intrinsics.checkNotNullParameter(settingList, "settingList");
        ArrayList arrayList = new ArrayList(zr.q.i(settingList));
        Iterator<E> it = settingList.iterator();
        while (it.hasNext()) {
            vj.a aVar = (vj.a) it.next();
            arrayList.add(new DeliverySegment(aVar.f33496a, aVar.f33497b));
        }
        s o10 = this.f32652g.b(arrayList).k(this.f14801b).o(this.f14800a);
        n nVar = new n(this);
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        dr.p l10 = o10.h(nVar, iVar, hVar, hVar).g(new o(this, i10)).l();
        cr.f fVar = new cr.f(new l7.b(this, 9));
        l10.b(fVar);
        Intrinsics.checkNotNullExpressionValue(fVar, "subscribe(...)");
        or.a.a(fVar, this.f14805f);
    }
}
