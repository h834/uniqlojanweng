package l7;

import com.fastretailing.data.account.entity.AccountLinkageResult;
import com.fastretailing.data.history.entity.SearchHistory;
import com.fastretailing.data.history.entity.SearchType;
import hj.j;
import in.f;
import in.v;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22233a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22234b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22235c;

    public /* synthetic */ c(int i10, Object obj, Object obj2) {
        this.f22233a = i10;
        this.f22235c = obj;
        this.f22234b = obj2;
    }

    @Override // yq.a
    public final void run() {
        boolean z10;
        double d5;
        boolean z11;
        int i10 = this.f22233a;
        boolean z12 = false;
        Object obj = this.f22234b;
        Object obj2 = this.f22235c;
        switch (i10) {
            case 0:
                p this$0 = (p) obj2;
                Pair<Boolean, AccountLinkageResult> cachedLinkage = (Pair) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(cachedLinkage, "$cachedLinkage");
                this$0.f22304i.c(cachedLinkage);
                return;
            case 1:
                e0 this$02 = (e0) obj2;
                Pair<Boolean, AccountLinkageResult> cachedLinkage2 = (Pair) obj;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(cachedLinkage2, "$cachedLinkage");
                this$02.f22257i.c(cachedLinkage2);
                return;
            case 2:
                z7.s this$03 = (z7.s) obj2;
                String id2 = (String) obj;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                Intrinsics.checkNotNullParameter(id2, "$id");
                this$03.f38124b.a(id2);
                return;
            case 3:
                String query = (String) obj2;
                d8.d this$04 = (d8.d) obj;
                Intrinsics.checkNotNullParameter(query, "$query");
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                if (query.length() == 0) {
                    z12 = true;
                }
                if (!z12) {
                    this$04.f11795a.b(new SearchHistory(0L, SearchType.KEYWORD, query, null, System.currentTimeMillis(), null, null, null, null, null, null, 0, null, null, 16361, null));
                    return;
                }
                return;
            case 4:
                q8.o this$05 = (q8.o) obj2;
                String eTag = (String) obj;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                Intrinsics.checkNotNullParameter(eTag, "$eTag");
                this$05.f28243a.T(eTag);
                return;
            case 5:
                tl.a item = (tl.a) obj2;
                tl.d this$06 = (tl.d) obj;
                Intrinsics.checkNotNullParameter(item, "$item");
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                String str = item.f31716b;
                if (str == null) {
                    str = "";
                }
                String str2 = str;
                String str3 = item.f31717c;
                double d10 = 0.0d;
                Double d11 = item.h;
                if (d11 != null) {
                    d5 = d11.doubleValue();
                } else {
                    d5 = 0.0d;
                }
                List<j.a> b9 = zr.o.b(new j.a(str2, str3, d5, item.f31722i));
                if (d11 != null) {
                    d10 = d11.doubleValue();
                }
                this$06.I5(b9, d10 * item.f31722i, j.b.DELETE_ITEM);
                return;
            case 6:
                uj.d accountMenu = (uj.d) obj2;
                in.f this$07 = (in.f) obj;
                f.a aVar = in.f.f17111l0;
                Intrinsics.checkNotNullParameter(accountMenu, "$accountMenu");
                Intrinsics.checkNotNullParameter(this$07, "this$0");
                uj.d[] values = uj.d.values();
                int length = values.length;
                int i11 = 0;
                int i12 = 0;
                while (i11 < length) {
                    uj.d dVar = values[i11];
                    int i13 = i12 + 1;
                    if (dVar == accountMenu) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    dVar.setSelected(z11);
                    this$07.f17117k0.q(i12);
                    i11++;
                    i12 = i13;
                }
                return;
            default:
                uj.p accountMenu2 = (uj.p) obj2;
                in.v this$08 = (in.v) obj;
                v.a aVar2 = in.v.f17145m0;
                Intrinsics.checkNotNullParameter(accountMenu2, "$accountMenu");
                Intrinsics.checkNotNullParameter(this$08, "this$0");
                uj.p[] values2 = uj.p.values();
                int length2 = values2.length;
                int i14 = 0;
                int i15 = 0;
                while (i14 < length2) {
                    uj.p pVar = values2[i14];
                    int i16 = i15 + 1;
                    if (pVar == accountMenu2) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    pVar.setSelected(z10);
                    this$08.f17151k0.q(i15);
                    i14++;
                    i15 = i16;
                }
                return;
        }
    }
}
