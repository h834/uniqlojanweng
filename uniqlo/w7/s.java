package w7;

import java.util.Collection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Extensions.kt */
/* loaded from: classes.dex */
public final class s {

    /* compiled from: Extensions.kt */
    /* loaded from: classes.dex */
    public static final class a extends ms.j implements Function1<Object, CharSequence> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f34097a = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final CharSequence invoke(Object it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.toString();
        }
    }

    @NotNull
    public static final dr.r a(@NotNull wq.b bVar, @NotNull a8.f devicesDataManager, boolean z10, @NotNull Function0 callingFunction) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(callingFunction, "callingFunction");
        k kVar = new k(z10, devicesDataManager, callingFunction);
        bVar.getClass();
        dr.r rVar = new dr.r(bVar, kVar);
        Intrinsics.checkNotNullExpressionValue(rVar, "onErrorResumeNext(...)");
        return rVar;
    }

    @NotNull
    public static final ir.s b(@NotNull wq.p pVar, @NotNull a8.f devicesDataManager, boolean z10, @NotNull Function0 callingFunction) {
        Intrinsics.checkNotNullParameter(pVar, "<this>");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(callingFunction, "callingFunction");
        n nVar = new n(z10, devicesDataManager, callingFunction);
        pVar.getClass();
        ir.s sVar = new ir.s(pVar, nVar);
        Intrinsics.checkNotNullExpressionValue(sVar, "onErrorResumeNext(...)");
        return sVar;
    }

    @NotNull
    public static final dr.r c(@NotNull wq.b bVar, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(handler, "handler");
        p pVar = new p(handler);
        bVar.getClass();
        dr.r rVar = new dr.r(bVar, pVar);
        Intrinsics.checkNotNullExpressionValue(rVar, "onErrorResumeNext(...)");
        return rVar;
    }

    @NotNull
    public static final ir.h d(@NotNull wq.p pVar, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(pVar, "<this>");
        Intrinsics.checkNotNullParameter(handler, "handler");
        o oVar = new o(handler);
        pVar.getClass();
        ir.h hVar = new ir.h(pVar, oVar);
        Intrinsics.checkNotNullExpressionValue(hVar, "flatMap(...)");
        return hVar;
    }

    @NotNull
    public static final dr.r e(@NotNull wq.b bVar, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(handler, "handler");
        r rVar = new r(handler);
        bVar.getClass();
        dr.r rVar2 = new dr.r(bVar, rVar);
        Intrinsics.checkNotNullExpressionValue(rVar2, "onErrorResumeNext(...)");
        return rVar2;
    }

    @NotNull
    public static final ir.h f(@NotNull wq.p pVar, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(pVar, "<this>");
        Intrinsics.checkNotNullParameter(handler, "handler");
        q qVar = new q(handler);
        pVar.getClass();
        ir.h hVar = new ir.h(pVar, qVar);
        Intrinsics.checkNotNullExpressionValue(hVar, "flatMap(...)");
        return hVar;
    }

    public static final String g(Collection<? extends Object> collection) {
        if (collection != null && (!collection.isEmpty())) {
            return zr.z.z(collection, ",", null, null, a.f34097a, 30);
        }
        return null;
    }

    public static final Integer h(Boolean bool) {
        if (Intrinsics.a(bool, Boolean.TRUE)) {
            return 1;
        }
        if (Intrinsics.a(bool, Boolean.FALSE)) {
            return 0;
        }
        if (bool == null) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }
}
