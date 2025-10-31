package at;

import kotlin.Unit;
import ls.n;
import ms.c0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SafeCollector.kt */
/* loaded from: classes2.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final n<zs.f<Object>, Object, cs.a<? super Unit>, Object> f6322a;

    /* compiled from: SafeCollector.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a extends ms.i implements n<zs.f<? super Object>, Object, cs.a<? super Unit>, Object> {

        /* renamed from: q, reason: collision with root package name */
        public static final a f6323q = new a();

        public a() {
            super(3, zs.f.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // ls.n
        public final Object a(zs.f<? super Object> fVar, Object obj, cs.a<? super Unit> aVar) {
            return fVar.d(obj, aVar);
        }
    }

    static {
        a aVar = a.f6323q;
        c0.b(3, aVar);
        f6322a = aVar;
    }
}
