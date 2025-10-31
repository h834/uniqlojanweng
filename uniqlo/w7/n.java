package w7;

import com.fastretailing.data.common.ApiException;
import com.fastretailing.data.common.SpaException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Extensions.kt */
/* loaded from: classes.dex */
public final class n<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f34090a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a8.f f34091b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0<wq.p<T>> f34092c;

    /* JADX WARN: Multi-variable type inference failed */
    public n(boolean z10, a8.f fVar, Function0<? extends wq.p<T>> function0) {
        this.f34090a = z10;
        this.f34091b = fVar;
        this.f34092c = function0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.a(r5, "#C-0001-0401") != false) goto L27;
     */
    @Override // yq.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        SpaException spaException;
        Integer num;
        Integer num2;
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        Function0<wq.p<T>> function0 = this.f34092c;
        a8.f fVar = this.f34091b;
        boolean z10 = this.f34090a;
        if (z10 && (error instanceof ApiException)) {
            ApiException apiException = (ApiException) error;
            if (apiException.f7977a == 401) {
                String str = apiException.f7978b;
                if (str != null) {
                    if (!Intrinsics.a(str, "#C-0000-0401")) {
                    }
                }
                wq.p<String> v4 = fVar.v(true);
                l lVar = new l(function0);
                v4.getClass();
                return new ir.h(v4, lVar);
            }
        }
        if (!z10 || !(error instanceof SpaException) || (num = (spaException = (SpaException) error).f7982a) == null || num.intValue() != 401 || (num2 = spaException.f7983b) == null || num2.intValue() != 201) {
            if (z10 && (error instanceof ApiException)) {
                ApiException apiException2 = (ApiException) error;
                if (apiException2.f7977a == 401 && Intrinsics.a(apiException2.f7978b, "#C-0003-0401")) {
                    dr.h a10 = fVar.a();
                    wq.p<String> v10 = fVar.v(true);
                    m mVar = new m(function0);
                    v10.getClass();
                    return a10.d(new ir.h(v10, mVar));
                }
            }
            return wq.p.e(error);
        }
        wq.p<String> v42 = fVar.v(true);
        l lVar2 = new l(function0);
        v42.getClass();
        return new ir.h(v42, lVar2);
    }
}
