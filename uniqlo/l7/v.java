package l7;

import com.fastretailing.data.account.entity.AccountLinkageResult;
import com.fastretailing.data.account.entity.AccountLinkageWithPayInfoResult;
import com.fastretailing.data.account.entity.PayStatus;
import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.common.entity.SpaErrorResponse;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;

/* compiled from: AccountDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class v<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0<Object, Object> f22322a;

    public v(e0<Object, Object> e0Var) {
        this.f22322a = e0Var;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        Integer num;
        String str;
        SpaErrorResponse.SpaError error;
        AccountLinkageWithPayInfoResult accountLinkageWithPayInfoResult;
        SPAResponseT sPAResponseT;
        st.d<T> result = (st.d) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        rt.z<T> zVar = result.f31366a;
        String str2 = null;
        if (zVar != null) {
            num = Integer.valueOf(zVar.f30223a.f26130d);
        } else {
            num = null;
        }
        int i10 = 0;
        e0<Object, Object> e0Var = this.f22322a;
        rt.z<T> zVar2 = result.f31366a;
        if (num != null && num.intValue() == 200) {
            if (zVar2 != null && (sPAResponseT = (SPAResponseT) zVar2.f30224b) != null) {
                accountLinkageWithPayInfoResult = (AccountLinkageWithPayInfoResult) sPAResponseT.getResult();
            } else {
                accountLinkageWithPayInfoResult = null;
            }
            if (accountLinkageWithPayInfoResult != null) {
                String sub = accountLinkageWithPayInfoResult.getSub();
                String ecMemberId = accountLinkageWithPayInfoResult.getEcMemberId();
                String deviceId = accountLinkageWithPayInfoResult.getDeviceId();
                PayStatus payStatus = accountLinkageWithPayInfoResult.getPayStatus();
                if (payStatus != null) {
                    str2 = payStatus.getText();
                }
                AccountLinkageResult accountLinkageResult = new AccountLinkageResult(sub, null, null, null, ecMemberId, deviceId, str2);
                e0Var.f22257i.c(new Pair<>(Boolean.TRUE, accountLinkageResult));
                i0 i0Var = e0Var.f22251b;
                i0Var.getClass();
                dr.h hVar = new dr.h(new h0(0, i0Var, accountLinkageResult, true));
                Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
                return hVar;
            }
            e0Var.f22257i.c(new Pair<>(Boolean.FALSE, null));
            return e0Var.f22254e.a();
        }
        if (num != null && num.intValue() == 401) {
            e0Var.getClass();
            if (zVar2 != null && !zVar2.a()) {
                jh.h hVar2 = new jh.h();
                ResponseBody responseBody = zVar2.f30225c;
                if (responseBody != null) {
                    str = responseBody.string();
                } else {
                    str = null;
                }
                SpaErrorResponse spaErrorResponse = (SpaErrorResponse) hVar2.d(SpaErrorResponse.class, str);
                if (spaErrorResponse != null && (error = spaErrorResponse.getError()) != null) {
                    i10 = error.getCode();
                }
            }
            if (i10 == 200) {
                e0Var.f22257i.c(new Pair<>(Boolean.FALSE, null));
                return e0Var.f22254e.a();
            }
        }
        return wq.b.i(e0Var.f22256g.c(result));
    }
}
