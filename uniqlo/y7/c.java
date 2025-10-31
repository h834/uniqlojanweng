package y7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import zl.j0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36714a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f36715b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f36716c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f36717d;

    public /* synthetic */ c(ArrayList arrayList, d dVar, List list) {
        this.f36715b = arrayList;
        this.f36717d = dVar;
        this.f36716c = list;
    }

    @Override // yq.a
    public final void run() {
        boolean z10;
        int i10 = this.f36714a;
        Object obj = this.f36716c;
        Object obj2 = this.f36717d;
        Object obj3 = this.f36715b;
        switch (i10) {
            case 0:
                List<String> values = (List) obj3;
                d this$0 = (d) obj2;
                List urls = (List) obj;
                Intrinsics.checkNotNullParameter(values, "$values");
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(urls, "$urls");
                for (String str : values) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : urls) {
                        if (((String) obj4).length() > 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            arrayList.add(obj4);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        this$0.f36718a.setCookie((String) it.next(), str);
                    }
                }
                this$0.f36718a.flush();
                return;
            default:
                j0 this$02 = (j0) obj3;
                String productId = (String) obj;
                String productName = (String) obj2;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(productId, "$productId");
                Intrinsics.checkNotNullParameter(productName, "$productName");
                this$02.f38689n.l(productId, productName);
                return;
        }
    }

    public /* synthetic */ c(j0 j0Var, String str, String str2) {
        this.f36715b = j0Var;
        this.f36716c = str;
        this.f36717d = str2;
    }
}
