package no;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ek.o;
import ij.ms;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ms.x;
import org.jetbrains.annotations.NotNull;

/* compiled from: LineUpImagePlusTextList.kt */
/* loaded from: classes2.dex */
public final class a extends RecyclerView.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f24582a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LinearLayoutManager f24583b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ms f24584c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f24585d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f24586e;

    public a(b bVar, LinearLayoutManager linearLayoutManager, ms msVar, x xVar, x xVar2) {
        this.f24582a = bVar;
        this.f24583b = linearLayoutManager;
        this.f24584c = msVar;
        this.f24585d = xVar;
        this.f24586e = xVar2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void b(@NotNull RecyclerView recyclerView, int i10, int i11) {
        boolean z10;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i10 < 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        b bVar = this.f24582a;
        bVar.f24591g = z10;
        List<? extends o> list = bVar.f24597n;
        if (list != null) {
            int y10 = bVar.y(list);
            int z11 = bVar.z(list);
            RecyclerView recyclerViewIndicator = this.f24584c.D;
            Intrinsics.checkNotNullExpressionValue(recyclerViewIndicator, "recyclerViewIndicator");
            bVar.A(list, y10, z11, recyclerViewIndicator);
            this.f24585d.f23715a = bVar.y(list);
            this.f24586e.f23715a = bVar.z(list);
            LinearLayoutManager linearLayoutManager = this.f24583b;
            if (linearLayoutManager.W0() == 0 && bVar.f24592i) {
                linearLayoutManager.p1(list.size() * 5, 0);
            }
        }
    }
}
