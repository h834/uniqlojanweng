package l7;

import android.util.Log;
import com.fastretailing.data.account.entity.AccountLinkageResult;
import hj.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class h0 implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22270a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f22271b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22272c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f22273d;

    public /* synthetic */ h0(int i10, Object obj, Object obj2, boolean z10) {
        this.f22270a = i10;
        this.f22271b = z10;
        this.f22272c = obj;
        this.f22273d = obj2;
    }

    @Override // yq.a
    public final void run() {
        double d5;
        double d10;
        String str;
        String str2;
        long j10;
        String str3;
        String str4;
        Long updateTimestamp;
        Long createTimestamp;
        int i10 = this.f22270a;
        boolean z10 = this.f22271b;
        Object obj = this.f22273d;
        Object obj2 = this.f22272c;
        switch (i10) {
            case 0:
                i0 this$0 = (i0) obj2;
                AccountLinkageResult accountLinkageResult = (AccountLinkageResult) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Log.d("LinkageLocal", "pre likage data : " + z10 + " : " + this$0.f22281a);
                if (z10) {
                    this$0.f22281a = accountLinkageResult;
                } else {
                    String str5 = null;
                    if (accountLinkageResult != null) {
                        str = accountLinkageResult.getSub();
                    } else {
                        str = null;
                    }
                    if (accountLinkageResult != null) {
                        str2 = accountLinkageResult.getAccountEmail();
                    } else {
                        str2 = null;
                    }
                    long j11 = 0;
                    if (accountLinkageResult != null && (createTimestamp = accountLinkageResult.getCreateTimestamp()) != null) {
                        j10 = createTimestamp.longValue();
                    } else {
                        j10 = 0;
                    }
                    Long valueOf = Long.valueOf(j10);
                    if (accountLinkageResult != null && (updateTimestamp = accountLinkageResult.getUpdateTimestamp()) != null) {
                        j11 = updateTimestamp.longValue();
                    }
                    Long valueOf2 = Long.valueOf(j11);
                    AccountLinkageResult accountLinkageResult2 = this$0.f22281a;
                    if (accountLinkageResult2 != null) {
                        str3 = accountLinkageResult2.getEcMemberId();
                    } else {
                        str3 = null;
                    }
                    AccountLinkageResult accountLinkageResult3 = this$0.f22281a;
                    if (accountLinkageResult3 != null) {
                        str4 = accountLinkageResult3.getDeviceId();
                    } else {
                        str4 = null;
                    }
                    AccountLinkageResult accountLinkageResult4 = this$0.f22281a;
                    if (accountLinkageResult4 != null) {
                        str5 = accountLinkageResult4.getPayStatus();
                    }
                    this$0.f22281a = new AccountLinkageResult(str, str2, valueOf, valueOf2, str3, str4, str5);
                }
                Log.d("LinkageLocal", "likage data : " + z10 + " : " + this$0.f22281a);
                return;
            default:
                List updatedList = (List) obj2;
                tl.d this$02 = (tl.d) obj;
                Intrinsics.checkNotNullParameter(updatedList, "$updatedList");
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                if (z10) {
                    List<tl.a> list = updatedList;
                    ArrayList arrayList = new ArrayList(zr.q.i(list));
                    double d11 = 0.0d;
                    for (tl.a aVar : list) {
                        Double d12 = aVar.h;
                        if (d12 != null) {
                            d5 = d12.doubleValue();
                        } else {
                            d5 = 0.0d;
                        }
                        d11 += d5 * aVar.f31722i;
                        String str6 = aVar.f31716b;
                        if (str6 == null) {
                            str6 = "";
                        }
                        String str7 = aVar.f31717c;
                        if (str7 == null) {
                            str7 = "";
                        }
                        Double d13 = aVar.h;
                        if (d13 != null) {
                            d10 = d13.doubleValue();
                        } else {
                            d10 = 0.0d;
                        }
                        arrayList.add(new j.a(str6, str7, d10, aVar.f31722i));
                    }
                    this$02.I5(arrayList, d11, j.b.DELETE_ALL);
                    return;
                }
                return;
        }
    }
}
