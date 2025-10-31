package androidx.work;

import android.content.Context;
import androidx.activity.l;
import androidx.work.d;
import es.j;
import g5.f;
import g5.k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import ws.h;
import ws.h0;
import ws.q1;
import ws.w0;
import yr.i;

/* compiled from: CoroutineWorker.kt */
@Metadata
/* loaded from: classes.dex */
public abstract class CoroutineWorker extends d {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final q1 f5958e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final r5.c<d.a> f5959f;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final dt.c f5960i;

    /* compiled from: CoroutineWorker.kt */
    @es.e(c = "androidx.work.CoroutineWorker$getForegroundInfoAsync$1", f = "CoroutineWorker.kt", l = {134}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    public static final class a extends j implements Function2<g0, cs.a<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public k f5961a;

        /* renamed from: b, reason: collision with root package name */
        public int f5962b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ k<f> f5963c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ CoroutineWorker f5964d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(k<f> kVar, CoroutineWorker coroutineWorker, cs.a<? super a> aVar) {
            super(2, aVar);
            this.f5963c = kVar;
            this.f5964d = coroutineWorker;
        }

        @Override // es.a
        @NotNull
        public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
            return new a(this.f5963c, this.f5964d, aVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(g0 g0Var, cs.a<? super Unit> aVar) {
            return ((a) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            ds.a aVar = ds.a.COROUTINE_SUSPENDED;
            int i10 = this.f5962b;
            if (i10 != 0) {
                if (i10 == 1) {
                    k kVar = this.f5961a;
                    i.b(obj);
                    kVar.f14612b.i(obj);
                    return Unit.f21786a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i.b(obj);
            this.f5961a = this.f5963c;
            this.f5962b = 1;
            this.f5964d.getClass();
            throw new IllegalStateException("Not implemented");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(@NotNull Context appContext, @NotNull WorkerParameters params) {
        super(appContext, params);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
        this.f5958e = new q1(null);
        r5.c<d.a> cVar = new r5.c<>();
        Intrinsics.checkNotNullExpressionValue(cVar, "create()");
        this.f5959f = cVar;
        cVar.d(new l(this, 8), this.f5994b.f5972d.c());
        this.f5960i = w0.f35006a;
    }

    @Override // androidx.work.d
    @NotNull
    public final ce.e<f> a() {
        q1 context = new q1(null);
        dt.c cVar = this.f5960i;
        cVar.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        bt.f a10 = h0.a(CoroutineContext.a.a(cVar, context));
        k kVar = new k(context);
        h.c(a10, null, new a(kVar, this, null), 3);
        return kVar;
    }

    @Override // androidx.work.d
    public final void c() {
        this.f5959f.cancel(false);
    }

    @Override // androidx.work.d
    @NotNull
    public final r5.c d() {
        h.c(h0.a(this.f5960i.plus(this.f5958e)), null, new b(this, null), 3);
        return this.f5959f;
    }

    public abstract Object f();
}
