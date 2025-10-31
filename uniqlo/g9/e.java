package g9;

import ag.j0;
import java.io.FileOutputStream;
import java.util.concurrent.Callable;
import jp.cafis.sppay.sdk.api.customer.CSPCustomerAccessTokenRegister;
import jp.cafis.sppay.sdk.dto.customer.CSPCustomerAccessTokenRegisterResultDto;
import jp.cafis.sppay.sdk.factory.CSPApiFactory;
import k9.j;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class e implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14682a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14683b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14684c;

    public /* synthetic */ e(int i10, Object obj, Object obj2) {
        this.f14682a = i10;
        this.f14683b = obj;
        this.f14684c = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f14682a) {
            case 0:
                String token = (String) this.f14683b;
                g this$0 = (g) this.f14684c;
                Intrinsics.checkNotNullParameter(token, "$token");
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                CSPCustomerAccessTokenRegister cSPCustomerAccessTokenRegister = (CSPCustomerAccessTokenRegister) CSPApiFactory.getApi(CSPCustomerAccessTokenRegister.class);
                cSPCustomerAccessTokenRegister.getDto().setcAccessToken(token);
                boolean execute = cSPCustomerAccessTokenRegister.execute();
                if (!execute) {
                    tr.b<Exception> bVar = this$0.f14692a;
                    CSPCustomerAccessTokenRegisterResultDto resultDto = cSPCustomerAccessTokenRegister.getResultDto();
                    Intrinsics.checkNotNullExpressionValue(resultDto, "getResultDto(...)");
                    bVar.c(new Exception(g.a("CSPCustomerAccessTokenRegister", resultDto)));
                }
                CSPCustomerAccessTokenRegisterResultDto resultDto2 = cSPCustomerAccessTokenRegister.getResultDto();
                Intrinsics.checkNotNullExpressionValue(resultDto2, "getResultDto(...)");
                return new j(execute, resultDto2);
            default:
                j0 j0Var = (j0) this.f14683b;
                com.google.protobuf.a aVar = (com.google.protobuf.a) this.f14684c;
                synchronized (j0Var) {
                    FileOutputStream openFileOutput = j0Var.f906a.openFileOutput(j0Var.f907b, 0);
                    try {
                        openFileOutput.write(aVar.p());
                        openFileOutput.close();
                    } finally {
                    }
                }
                return aVar;
        }
    }
}
