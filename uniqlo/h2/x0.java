package h2;

import android.util.Pair;
import android.view.View;
import androidx.media3.exoplayer.drm.b;
import androidx.media3.exoplayer.source.i;
import ko.j;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class x0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15449a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f15450b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15451c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f15452d;

    public /* synthetic */ x0(Object obj, int i10, int i11, Object obj2) {
        this.f15449a = i11;
        this.f15451c = obj;
        this.f15452d = obj2;
        this.f15450b = i10;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, androidx.recyclerview.widget.RecyclerView$d0] */
    @Override // java.lang.Runnable
    public final void run() {
        int i10;
        int i11 = this.f15449a;
        int i12 = this.f15450b;
        Object obj = this.f15452d;
        Object obj2 = this.f15451c;
        switch (i11) {
            case 0:
                Pair pair = (Pair) obj;
                a1.this.h.j0(((Integer) pair.first).intValue(), (i.b) pair.second, i12);
                return;
            case 1:
                b.a aVar = (b.a) obj2;
                androidx.media3.exoplayer.drm.b bVar = (androidx.media3.exoplayer.drm.b) obj;
                int i13 = aVar.f4653a;
                bVar.getClass();
                bVar.j0(i13, aVar.f4654b, i12);
                return;
            default:
                ms.y viewHolder = (ms.y) obj2;
                ko.j this$0 = (ko.j) obj;
                j.b bVar2 = ko.j.f21586h1;
                Intrinsics.checkNotNullParameter(viewHolder, "$viewHolder");
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                ?? G = this$0.t0().F.G(i12);
                viewHolder.f23716a = G;
                if (G != 0) {
                    View view = G.f5531a;
                    if (view != null) {
                        i10 = view.getBottom();
                    } else {
                        i10 = 0;
                    }
                    this$0.A0(i10);
                    return;
                }
                return;
        }
    }
}
