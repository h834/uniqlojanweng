package nj;

import androidx.work.d;
import com.uniqlo.ja.catalogue.notification.FcmWorker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FcmWorker.kt */
/* loaded from: classes2.dex */
public final class d<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FcmWorker f24440a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ oj.a f24441b;

    public d(FcmWorker fcmWorker, oj.a aVar) {
        this.f24440a = fcmWorker;
        this.f24441b = aVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        oj.b it = (oj.b) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.a("FcmWorker :: getMessageTransitionStream : " + it, new Object[0]);
        if (!it.f25864a) {
            FcmWorker fcmWorker = this.f24440a;
            oj.a aVar = this.f24441b;
            fcmWorker.i(aVar.e(), it.f25866c, aVar.f(), aVar.h(), aVar.b(), aVar.d(), aVar.c());
            return new d.a.c();
        }
        return new d.a.C0058a();
    }
}
