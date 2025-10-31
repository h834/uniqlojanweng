package j4;

import a7.g;
import android.net.Uri;
import android.view.InputEvent;
import es.j;
import k4.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import ws.h;
import ws.h0;
import ws.w0;
import yr.i;

/* compiled from: MeasurementManagerFutures.kt */
/* loaded from: classes.dex */
public abstract class a {

    /* compiled from: MeasurementManagerFutures.kt */
    /* renamed from: j4.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0253a extends a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final k4.e f17777a;

        /* compiled from: MeasurementManagerFutures.kt */
        @es.e(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$deleteRegistrationsAsync$1", f = "MeasurementManagerFutures.kt", l = {122}, m = "invokeSuspend")
        /* renamed from: j4.a$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0254a extends j implements Function2<g0, cs.a<? super Unit>, Object> {

            /* renamed from: a, reason: collision with root package name */
            public int f17778a;

            public C0254a(cs.a aVar) {
                super(2, aVar);
            }

            @Override // es.a
            @NotNull
            public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
                return new C0254a(aVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(g0 g0Var, cs.a<? super Unit> aVar) {
                return ((C0254a) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
            }

            @Override // es.a
            public final Object invokeSuspend(@NotNull Object obj) {
                ds.a aVar = ds.a.COROUTINE_SUSPENDED;
                int i10 = this.f17778a;
                if (i10 != 0) {
                    if (i10 == 1) {
                        i.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    i.b(obj);
                    k4.e eVar = C0253a.this.f17777a;
                    this.f17778a = 1;
                    if (eVar.a(null, this) == aVar) {
                        return aVar;
                    }
                }
                return Unit.f21786a;
            }
        }

        /* compiled from: MeasurementManagerFutures.kt */
        @es.e(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$getMeasurementApiStatusAsync$1", f = "MeasurementManagerFutures.kt", l = {169}, m = "invokeSuspend")
        /* renamed from: j4.a$a$b */
        /* loaded from: classes.dex */
        public static final class b extends j implements Function2<g0, cs.a<? super Integer>, Object> {

            /* renamed from: a, reason: collision with root package name */
            public int f17780a;

            public b(cs.a<? super b> aVar) {
                super(2, aVar);
            }

            @Override // es.a
            @NotNull
            public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
                return new b(aVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(g0 g0Var, cs.a<? super Integer> aVar) {
                return ((b) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
            }

            @Override // es.a
            public final Object invokeSuspend(@NotNull Object obj) {
                ds.a aVar = ds.a.COROUTINE_SUSPENDED;
                int i10 = this.f17780a;
                if (i10 != 0) {
                    if (i10 == 1) {
                        i.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    i.b(obj);
                    k4.e eVar = C0253a.this.f17777a;
                    this.f17780a = 1;
                    obj = eVar.b(this);
                    if (obj == aVar) {
                        return aVar;
                    }
                }
                return obj;
            }
        }

        /* compiled from: MeasurementManagerFutures.kt */
        @es.e(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerSourceAsync$1", f = "MeasurementManagerFutures.kt", l = {133}, m = "invokeSuspend")
        /* renamed from: j4.a$a$c */
        /* loaded from: classes.dex */
        public static final class c extends j implements Function2<g0, cs.a<? super Unit>, Object> {

            /* renamed from: a, reason: collision with root package name */
            public int f17782a;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Uri f17784c;

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ InputEvent f17785d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Uri uri, InputEvent inputEvent, cs.a<? super c> aVar) {
                super(2, aVar);
                this.f17784c = uri;
                this.f17785d = inputEvent;
            }

            @Override // es.a
            @NotNull
            public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
                return new c(this.f17784c, this.f17785d, aVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(g0 g0Var, cs.a<? super Unit> aVar) {
                return ((c) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
            }

            @Override // es.a
            public final Object invokeSuspend(@NotNull Object obj) {
                ds.a aVar = ds.a.COROUTINE_SUSPENDED;
                int i10 = this.f17782a;
                if (i10 != 0) {
                    if (i10 == 1) {
                        i.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    i.b(obj);
                    k4.e eVar = C0253a.this.f17777a;
                    this.f17782a = 1;
                    if (eVar.c(this.f17784c, this.f17785d, this) == aVar) {
                        return aVar;
                    }
                }
                return Unit.f21786a;
            }
        }

        /* compiled from: MeasurementManagerFutures.kt */
        @es.e(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerTriggerAsync$1", f = "MeasurementManagerFutures.kt", l = {141}, m = "invokeSuspend")
        /* renamed from: j4.a$a$d */
        /* loaded from: classes.dex */
        public static final class d extends j implements Function2<g0, cs.a<? super Unit>, Object> {

            /* renamed from: a, reason: collision with root package name */
            public int f17786a;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Uri f17788c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Uri uri, cs.a<? super d> aVar) {
                super(2, aVar);
                this.f17788c = uri;
            }

            @Override // es.a
            @NotNull
            public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
                return new d(this.f17788c, aVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(g0 g0Var, cs.a<? super Unit> aVar) {
                return ((d) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
            }

            @Override // es.a
            public final Object invokeSuspend(@NotNull Object obj) {
                ds.a aVar = ds.a.COROUTINE_SUSPENDED;
                int i10 = this.f17786a;
                if (i10 != 0) {
                    if (i10 == 1) {
                        i.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    i.b(obj);
                    k4.e eVar = C0253a.this.f17777a;
                    this.f17786a = 1;
                    if (eVar.d(this.f17788c, this) == aVar) {
                        return aVar;
                    }
                }
                return Unit.f21786a;
            }
        }

        /* compiled from: MeasurementManagerFutures.kt */
        @es.e(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerWebSourceAsync$1", f = "MeasurementManagerFutures.kt", l = {151}, m = "invokeSuspend")
        /* renamed from: j4.a$a$e */
        /* loaded from: classes.dex */
        public static final class e extends j implements Function2<g0, cs.a<? super Unit>, Object> {

            /* renamed from: a, reason: collision with root package name */
            public int f17789a;

            public e(cs.a aVar) {
                super(2, aVar);
            }

            @Override // es.a
            @NotNull
            public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
                return new e(aVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(g0 g0Var, cs.a<? super Unit> aVar) {
                return ((e) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
            }

            @Override // es.a
            public final Object invokeSuspend(@NotNull Object obj) {
                ds.a aVar = ds.a.COROUTINE_SUSPENDED;
                int i10 = this.f17789a;
                if (i10 != 0) {
                    if (i10 == 1) {
                        i.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    i.b(obj);
                    k4.e eVar = C0253a.this.f17777a;
                    this.f17789a = 1;
                    if (eVar.e(null, this) == aVar) {
                        return aVar;
                    }
                }
                return Unit.f21786a;
            }
        }

        /* compiled from: MeasurementManagerFutures.kt */
        @es.e(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerWebTriggerAsync$1", f = "MeasurementManagerFutures.kt", l = {161}, m = "invokeSuspend")
        /* renamed from: j4.a$a$f */
        /* loaded from: classes.dex */
        public static final class f extends j implements Function2<g0, cs.a<? super Unit>, Object> {

            /* renamed from: a, reason: collision with root package name */
            public int f17791a;

            public f(cs.a aVar) {
                super(2, aVar);
            }

            @Override // es.a
            @NotNull
            public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
                return new f(aVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(g0 g0Var, cs.a<? super Unit> aVar) {
                return ((f) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
            }

            @Override // es.a
            public final Object invokeSuspend(@NotNull Object obj) {
                ds.a aVar = ds.a.COROUTINE_SUSPENDED;
                int i10 = this.f17791a;
                if (i10 != 0) {
                    if (i10 == 1) {
                        i.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    i.b(obj);
                    k4.e eVar = C0253a.this.f17777a;
                    this.f17791a = 1;
                    if (eVar.f(null, this) == aVar) {
                        return aVar;
                    }
                }
                return Unit.f21786a;
            }
        }

        public C0253a(@NotNull e.a mMeasurementManager) {
            Intrinsics.checkNotNullParameter(mMeasurementManager, "mMeasurementManager");
            this.f17777a = mMeasurementManager;
        }

        @Override // j4.a
        @NotNull
        public ce.e<Integer> a() {
            return g.A(h.a(h0.a(w0.f35006a), new b(null)));
        }

        @Override // j4.a
        @NotNull
        public ce.e<Unit> b(@NotNull Uri trigger) {
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            return g.A(h.a(h0.a(w0.f35006a), new d(trigger, null)));
        }

        @NotNull
        public ce.e<Unit> c(@NotNull k4.a deletionRequest) {
            Intrinsics.checkNotNullParameter(deletionRequest, "deletionRequest");
            return g.A(h.a(h0.a(w0.f35006a), new C0254a(null)));
        }

        @NotNull
        public ce.e<Unit> d(@NotNull Uri attributionSource, InputEvent inputEvent) {
            Intrinsics.checkNotNullParameter(attributionSource, "attributionSource");
            return g.A(h.a(h0.a(w0.f35006a), new c(attributionSource, inputEvent, null)));
        }

        @NotNull
        public ce.e<Unit> e(@NotNull k4.f request) {
            Intrinsics.checkNotNullParameter(request, "request");
            return g.A(h.a(h0.a(w0.f35006a), new e(null)));
        }

        @NotNull
        public ce.e<Unit> f(@NotNull k4.g request) {
            Intrinsics.checkNotNullParameter(request, "request");
            return g.A(h.a(h0.a(w0.f35006a), new f(null)));
        }
    }

    @NotNull
    public abstract ce.e<Integer> a();

    @NotNull
    public abstract ce.e<Unit> b(@NotNull Uri uri);
}
