package g9;

import com.facebook.stetho.common.Utf8Charset;
import com.fastretailing.uqpay.exceptions.CspRegisterBankException;
import java.io.FileOutputStream;
import java.util.concurrent.Callable;
import jp.cafis.sppay.sdk.api.account.instant.CSPAccountInstantInputInformationQuery;
import jp.cafis.sppay.sdk.dto.account.instant.CSPAccountInstantInputInformationQueryResultDto;
import jp.cafis.sppay.sdk.factory.CSPApiFactory;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14671a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14672b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14673c;

    public /* synthetic */ c(int i10, Object obj, Object obj2) {
        this.f14671a = i10;
        this.f14672b = obj;
        this.f14673c = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f14671a) {
            case 0:
                String bankCode = (String) this.f14672b;
                g this$0 = (g) this.f14673c;
                Intrinsics.checkNotNullParameter(bankCode, "$bankCode");
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                CSPAccountInstantInputInformationQuery cSPAccountInstantInputInformationQuery = (CSPAccountInstantInputInformationQuery) CSPApiFactory.getApi(CSPAccountInstantInputInformationQuery.class);
                cSPAccountInstantInputInformationQuery.getDto().setBankCode(bankCode);
                if (cSPAccountInstantInputInformationQuery.execute()) {
                    return cSPAccountInstantInputInformationQuery.getResultDto();
                }
                vt.a.f33658a.a("CSPAccountInstantInputInformationQuery:: error statusCode : " + cSPAccountInstantInputInformationQuery.getResultDto().getStatusCode() + ", message : " + cSPAccountInstantInputInformationQuery.getResultDto().getErrorMessage() + ", type = " + cSPAccountInstantInputInformationQuery.getResultDto().getDevelopmentMessage(), new Object[0]);
                String errorMessage = cSPAccountInstantInputInformationQuery.getResultDto().getErrorMessage();
                t9.a aVar = new t9.a(cSPAccountInstantInputInformationQuery.getResultDto().getDevelopmentMessage());
                CSPAccountInstantInputInformationQueryResultDto resultDto = cSPAccountInstantInputInformationQuery.getResultDto();
                Intrinsics.checkNotNullExpressionValue(resultDto, "getResultDto(...)");
                this$0.getClass();
                throw new CspRegisterBankException(errorMessage, aVar, g.a("CSPAccountInstantInputInformationQuery", resultDto));
            case 1:
                ah.d dVar = (ah.d) this.f14672b;
                ah.e eVar = (ah.e) this.f14673c;
                com.google.firebase.remoteconfig.internal.c cVar = dVar.h;
                synchronized (cVar.f10157b) {
                    cVar.f10156a.edit().putLong("fetch_timeout_in_seconds", eVar.f1000a).putLong("minimum_fetch_interval_in_seconds", eVar.f1001b).commit();
                }
                return null;
            default:
                bh.b bVar = (bh.b) this.f14672b;
                bh.c cVar2 = (bh.c) this.f14673c;
                bh.g gVar = bVar.f6779b;
                synchronized (gVar) {
                    FileOutputStream openFileOutput = gVar.f6804a.openFileOutput(gVar.f6805b, 0);
                    try {
                        openFileOutput.write(cVar2.toString().getBytes(Utf8Charset.NAME));
                    } finally {
                        openFileOutput.close();
                    }
                }
                return null;
        }
    }
}
