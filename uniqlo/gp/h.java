package gp;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: GroupieViewHolder.java */
/* loaded from: classes2.dex */
public class h extends RecyclerView.d0 {
    public i u;

    /* renamed from: v, reason: collision with root package name */
    public k f14962v;

    /* renamed from: w, reason: collision with root package name */
    public final a f14963w;

    /* compiled from: GroupieViewHolder.java */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(@NonNull View view) {
            h hVar = h.this;
            if (hVar.f14962v != null && hVar.c() != -1) {
                hVar.f14962v.d(hVar.u, view);
            }
        }
    }

    /* compiled from: GroupieViewHolder.java */
    /* loaded from: classes2.dex */
    public class b implements View.OnLongClickListener {
        public b() {
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(@NonNull View view) {
            h.this.getClass();
            return false;
        }
    }

    public h(@NonNull View view) {
        super(view);
        this.f14963w = new a();
        new b();
    }
}
