package d9;

import androidx.recyclerview.widget.RecyclerView;
import com.facebook.stetho.server.http.HttpStatus;
import ij.io;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecyclerViewViewVisibilityController.kt */
/* loaded from: classes.dex */
public abstract class o extends RecyclerView.s {

    /* renamed from: a, reason: collision with root package name */
    public int f11808a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f11809b = true;

    /* renamed from: c, reason: collision with root package name */
    public final int f11810c = HttpStatus.HTTP_OK;

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void b(@NotNull RecyclerView recyclerView, int i10, int i11) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (this.f11809b && this.f11808a > this.f11810c) {
            io ioVar = po.p.this.f27825w0;
            if (ioVar != null) {
                ioVar.J.C.setVisibility(8);
                this.f11808a = 0;
                this.f11809b = false;
            } else {
                Intrinsics.k("binding");
                throw null;
            }
        } else if (recyclerView.computeVerticalScrollOffset() == 0) {
            io ioVar2 = po.p.this.f27825w0;
            if (ioVar2 != null) {
                ioVar2.J.C.setVisibility(0);
                this.f11808a = 0;
                this.f11809b = true;
            } else {
                Intrinsics.k("binding");
                throw null;
            }
        }
        boolean z10 = this.f11809b;
        if ((z10 && i11 > 0) || (!z10 && i11 < 0)) {
            this.f11808a += i11;
        }
    }
}
