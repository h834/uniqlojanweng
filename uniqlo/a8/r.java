package a8;

import com.fastretailing.data.common.ApiException;
import com.fastretailing.data.common.SpaException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevicesDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class r<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f427a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f428b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f429c;

    public r(i iVar, String str, String str2) {
        this.f427a = iVar;
        this.f428b = str;
        this.f429c = str2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0059, code lost:
    
        if (r1.intValue() != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0021, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.a(r1.f7978b, "#C-0000-0404") != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x005b, code lost:
    
        r1 = true;
     */
    @Override // yq.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        boolean z10;
        Throwable ex = (Throwable) obj;
        Intrinsics.checkNotNullParameter(ex, "ex");
        i iVar = this.f427a;
        iVar.getClass();
        if (ex instanceof ApiException) {
            ApiException apiException = (ApiException) ex;
            if (apiException.f7977a == 404) {
            }
            z10 = false;
        } else {
            if (ex instanceof SpaException) {
                te.c a10 = te.c.a();
                StringBuilder sb2 = new StringBuilder("PUT devices/auth returns 404. errorCode: ");
                SpaException spaException = (SpaException) ex;
                sb2.append(spaException.f7983b);
                a10.b(sb2.toString());
                a10.c(ex);
                Integer num = spaException.f7982a;
                if (num != null) {
                    if (num.intValue() == 404) {
                        Integer num2 = spaException.f7983b;
                        if (num2 != null) {
                        }
                    }
                }
            }
            z10 = false;
        }
        if (z10) {
            ir.m f10 = wq.p.f(new Pair(this.f428b, this.f429c));
            Intrinsics.checkNotNullExpressionValue(f10, "just(...)");
            return new dr.j(iVar.c(f10));
        }
        return wq.b.i(ex);
    }
}
