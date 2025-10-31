package l7;

import com.fastretailing.data.account.entity.AccountLinkageResult;
import com.fastretailing.data.coupon.entity.CouponItem;
import com.fastretailing.data.coupon.entity.CouponItem_;
import com.fastretailing.data.personalcheckout.entity.ScanProduct;
import com.fastretailing.data.preferences.entity.VideoSetting;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import q8.t0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class r implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22308a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22309b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22310c;

    public /* synthetic */ r(int i10, Object obj, Object obj2) {
        this.f22308a = i10;
        this.f22309b = obj;
        this.f22310c = obj2;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f22308a;
        Object obj = this.f22310c;
        Object obj2 = this.f22309b;
        switch (i10) {
            case 0:
                e0 this$0 = (e0) obj2;
                Pair<Boolean, AccountLinkageResult> cachedLinkage = (Pair) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(cachedLinkage, "$cachedLinkage");
                this$0.f22257i.c(cachedLinkage);
                return;
            case 1:
                z7.j this$02 = (z7.j) obj2;
                String id2 = (String) obj;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(id2, "$id");
                this$02.f38101b.a(id2);
                return;
            case 2:
                z7.u this$03 = (z7.u) obj2;
                List memberCouponIds = (List) obj;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                Intrinsics.checkNotNullParameter(memberCouponIds, "$memberCouponIds");
                QueryBuilder<CouponItem> builder = this$03.f38134b.i();
                Intrinsics.checkNotNullExpressionValue(builder, "builder");
                io.objectbox.f<CouponItem> memberCouponId = CouponItem_.memberCouponId;
                Intrinsics.checkNotNullExpressionValue(memberCouponId, "memberCouponId");
                builder.h(memberCouponId, (String[]) memberCouponIds.toArray(new String[0]), QueryBuilder.b.CASE_INSENSITIVE);
                Intrinsics.checkNotNullExpressionValue(builder, "`in`(property, values, stringOrder)");
                Query<CouponItem> a10 = builder.a();
                Intrinsics.checkNotNullExpressionValue(a10, "builder.build()");
                List<CouponItem> M = a10.M();
                Intrinsics.checkNotNullExpressionValue(M, "find(...)");
                List<CouponItem> list = M;
                ArrayList arrayList = new ArrayList(zr.q.i(list));
                for (CouponItem couponItem : list) {
                    Intrinsics.c(couponItem);
                    arrayList.add(CouponItem.copy$default(couponItem, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Boolean.TRUE, Boolean.FALSE, null, 163839, null));
                }
                this$03.f38134b.h(arrayList);
                return;
            case 3:
                k8.j this$04 = (k8.j) obj2;
                String messageId = (String) obj;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                Intrinsics.checkNotNullParameter(messageId, "$messageId");
                k8.k kVar = this$04.f20635b;
                kVar.getClass();
                Intrinsics.checkNotNullParameter(messageId, "messageId");
                List<String> a11 = kVar.a();
                if (a11 == null) {
                    a11 = zr.b0.f39229a;
                }
                ArrayList O = zr.z.O(a11);
                if (!O.contains(messageId)) {
                    O.add(messageId);
                    try {
                        FileWriter fileWriter = new FileWriter(kVar.f20643b, false);
                        try {
                            kVar.f20644c.k(O, fileWriter);
                            Unit unit = Unit.f21786a;
                            aj.t.F(fileWriter, null);
                            return;
                        } finally {
                        }
                    } catch (IOException unused) {
                        return;
                    }
                } else {
                    return;
                }
            case 4:
                p8.f this$05 = (p8.f) obj2;
                String l2Id = (String) obj;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                Intrinsics.checkNotNullParameter(l2Id, "$l2Id");
                List<ScanProduct> e10 = this$05.e();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : e10) {
                    if (Intrinsics.a(((ScanProduct) obj3).getL2Id(), l2Id)) {
                        arrayList2.add(obj3);
                    }
                }
                this$05.e().removeAll(arrayList2);
                this$05.f(this$05.e());
                return;
            case 5:
                t0 this$06 = (t0) obj2;
                VideoSetting value = (VideoSetting) obj;
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                Intrinsics.checkNotNullParameter(value, "$value");
                this$06.f28267a.R(value);
                return;
            case 6:
                t0 this$07 = (t0) obj2;
                String id3 = (String) obj;
                Intrinsics.checkNotNullParameter(this$07, "this$0");
                Intrinsics.checkNotNullParameter(id3, "$id");
                this$07.f28267a.d0(id3);
                return;
            case 7:
                n9.j payStatus = (n9.j) obj2;
                h9.q this$08 = (h9.q) obj;
                Intrinsics.checkNotNullParameter(payStatus, "$payStatus");
                Intrinsics.checkNotNullParameter(this$08, "this$0");
                vt.a.f33658a.a("[PaymentDataManager] putPayStatus status = " + payStatus, new Object[0]);
                tr.a<n9.j> aVar = this$08.u;
                if (aVar != null) {
                    aVar.c(payStatus);
                    return;
                } else {
                    Intrinsics.k("paymentFeatureSubject");
                    throw null;
                }
            default:
                zm.e this$09 = (zm.e) obj2;
                String token = (String) obj;
                Intrinsics.checkNotNullParameter(this$09, "this$0");
                Intrinsics.checkNotNullParameter(token, "$token");
                this$09.f39085r.c(token);
                return;
        }
    }
}
