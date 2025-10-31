package kl;

import an.i1;
import ar.a;
import dr.p;
import dr.s;
import gk.o;
import hr.f0;
import hr.h0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.w;
import wq.o;

/* compiled from: MessageHistoryUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class b extends gk.a implements kl.a {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final w f21429g;

    @NotNull
    public final s7.a<sk.w, hl.h, bk.a, hl.a, hl.d> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final k8.a<ll.b> f21430i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final tr.a<List<String>> f21431j;

    /* compiled from: MessageHistoryUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function1<List<? extends String>, Unit> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends String> list) {
            List<? extends String> messageList = list;
            Intrinsics.checkNotNullParameter(messageList, "messageList");
            b.this.f21431j.c(messageList);
            return Unit.f21786a;
        }
    }

    /* compiled from: MessageHistoryUseCaseImpl.kt */
    /* renamed from: kl.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0275b<T> implements yq.e {
        public C0275b() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            xq.b it = (xq.b) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            b.this.D5();
        }
    }

    /* compiled from: MessageHistoryUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function0<Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function0<Unit> f21434a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function0<Unit> function0) {
            super(0);
            this.f21434a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            Function0<Unit> function0 = this.f21434a;
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: MessageHistoryUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function0<Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f21436b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.f21436b = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            b.this.C0(this.f21436b);
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull o subscribeOnScheduler, @NotNull o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull w commonPreferencesDataManager, @NotNull s7.a<sk.w, hl.h, bk.a, hl.a, hl.d> cmsDataManager, @NotNull k8.a<ll.b> messageDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        Intrinsics.checkNotNullParameter(cmsDataManager, "cmsDataManager");
        Intrinsics.checkNotNullParameter(messageDataManager, "messageDataManager");
        this.f21429g = commonPreferencesDataManager;
        this.h = cmsDataManager;
        this.f21430i = messageDataManager;
        tr.a<List<String>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f21431j = D;
    }

    @Override // kl.a
    @NotNull
    public final wq.j<sk.w> B1() {
        return this.h.E0();
    }

    @Override // kl.a
    public final void C0(@NotNull String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        F5(this.f21430i.C0(messageId), o.c.RETRY, new d(messageId));
    }

    @Override // kl.a
    @NotNull
    public final f0 G1() {
        h0 source2 = this.f21430i.F0().r(this.f14801b);
        Intrinsics.checkNotNullExpressionValue(source2, "observeOn(...)");
        tr.a<List<String>> source1 = this.f21431j;
        Intrinsics.checkNotNullParameter(source1, "source1");
        Intrinsics.checkNotNullParameter(source2, "source2");
        wq.j f10 = wq.j.f(source1, source2, or.b.f26907a);
        Intrinsics.checkNotNullExpressionValue(f10, "Observable.combineLatest…> { t1, t2 -> t1 to t2 })");
        kl.c cVar = new kl.c(this);
        f10.getClass();
        f0 f0Var = new f0(f10, cVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // kl.a
    public final void N3() {
        s o10 = this.h.C0(true).k(this.f14801b).o(this.f14800a);
        C0275b c0275b = new C0275b();
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        p l10 = o10.h(c0275b, iVar, hVar, hVar).l();
        cr.f fVar = new cr.f(new o7.b(this, 10));
        l10.b(fVar);
        Intrinsics.checkNotNullExpressionValue(fVar, "subscribe(...)");
        or.a.a(fVar, this.f14805f);
    }

    @Override // kl.a
    public final void T() {
        or.c.d(this.f21430i.T(), or.c.f26909b, new a());
    }

    @Override // kl.a
    @NotNull
    public final String a() {
        return this.f21429g.a();
    }

    @Override // kl.a
    @NotNull
    public final String e() {
        return this.f21429g.e();
    }

    @Override // kl.a
    public final void y1(Function0<Unit> function0) {
        F5(this.f21430i.J0(null, null, 100, true, this.f21429g.e()), o.c.RETRY, new c(function0));
    }
}
