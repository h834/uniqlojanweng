package i2;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import com.uniqlo.ja.catalogue.screen.storelist.StoreListUseCaseImpl;
import d2.j;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class x implements j.a, yq.j, re.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16863a;

    public /* synthetic */ x(int i10) {
        this.f16863a = i10;
    }

    @Override // yq.j
    public Object apply(Object obj) {
        switch (this.f16863a) {
            case 0:
                Throwable it = (Throwable) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                return new SPAResponseT(null, null);
            case 1:
                Throwable it2 = (Throwable) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                return Boolean.FALSE;
            case 2:
                Throwable it3 = (Throwable) obj;
                Intrinsics.checkNotNullParameter(it3, "it");
                return Boolean.FALSE;
            default:
                Throwable it4 = (Throwable) obj;
                Pair<Double, Double> pair = StoreListUseCaseImpl.f10666y;
                Intrinsics.checkNotNullParameter(it4, "it");
                return new zm.a("", "", "", "", 4, "", -130560);
        }
    }

    @Override // re.d
    public Object g(re.r rVar) {
        fh.d0 components$lambda$1;
        ba.i lambda$getComponents$0;
        switch (this.f16863a) {
            case 0:
                return ExecutorsRegistrar.f9877a.get();
            case 1:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(rVar);
                return lambda$getComponents$0;
            default:
                components$lambda$1 = FirebaseSessionsRegistrar.getComponents$lambda$1(rVar);
                return components$lambda$1;
        }
    }

    @Override // d2.j.a
    public void invoke(Object obj) {
        switch (this.f16863a) {
            case 0:
                ((b) obj).getClass();
                return;
            case 1:
                ((b) obj).getClass();
                return;
            default:
                ((b) obj).getClass();
                return;
        }
    }
}
