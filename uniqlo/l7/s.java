package l7;

import com.fastretailing.data.account.entity.AccountLinkageResult;
import com.fastretailing.data.account.entity.AccountLinkageResultSpa;
import com.fastretailing.data.account.entity.ChannelKey;
import com.fastretailing.data.common.entity.SPAResponseT;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class s<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0<Object, Object> f22311a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f22312b;

    public s(e0<Object, Object> e0Var, boolean z10) {
        this.f22311a = e0Var;
        this.f22312b = z10;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        Integer num;
        AccountLinkageResult accountLinkageResult;
        SPAResponseT sPAResponseT;
        List list;
        boolean z10;
        st.d<T> result = (st.d) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        rt.z<T> zVar = result.f31366a;
        if (zVar != null) {
            num = Integer.valueOf(zVar.f30223a.f26130d);
        } else {
            num = null;
        }
        e0<Object, Object> e0Var = this.f22311a;
        if (num != null && num.intValue() == 200) {
            rt.z<T> zVar2 = result.f31366a;
            if (zVar2 != null && (sPAResponseT = (SPAResponseT) zVar2.f30224b) != null && (list = (List) sPAResponseT.getResult()) != null) {
                ArrayList arrayList = new ArrayList();
                for (T t7 : list) {
                    AccountLinkageResultSpa accountLinkageResultSpa = (AccountLinkageResultSpa) t7;
                    if (accountLinkageResultSpa.getChannelKey() != ChannelKey.GDS_JP && accountLinkageResultSpa.getChannelKey() != ChannelKey.PLST && accountLinkageResultSpa.getChannelKey() != ChannelKey.UQDW_US) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (z10) {
                        arrayList.add(t7);
                    }
                }
                ArrayList arrayList2 = new ArrayList(zr.q.i(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    AccountLinkageResultSpa accountLinkageResultSpa2 = (AccountLinkageResultSpa) it.next();
                    arrayList2.add(new AccountLinkageResult(accountLinkageResultSpa2.getSub(), accountLinkageResultSpa2.getAccountEmail(), Long.valueOf(accountLinkageResultSpa2.getCreateTimestamp()), Long.valueOf(accountLinkageResultSpa2.getUpdateTimestamp()), accountLinkageResultSpa2.getMemberId(), null, null));
                }
                accountLinkageResult = (AccountLinkageResult) zr.z.v(arrayList2);
            } else {
                accountLinkageResult = null;
            }
            if (accountLinkageResult != null) {
                e0Var.f22257i.c(new Pair<>(Boolean.TRUE, accountLinkageResult));
                i0 i0Var = e0Var.f22251b;
                i0Var.getClass();
                dr.h hVar = new dr.h(new h0(0, i0Var, accountLinkageResult, this.f22312b));
                Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
                return hVar;
            }
            e0Var.f22257i.c(new Pair<>(Boolean.FALSE, null));
            return e0Var.f22254e.a();
        }
        return wq.b.i(e0Var.f22256g.c(result));
    }
}
