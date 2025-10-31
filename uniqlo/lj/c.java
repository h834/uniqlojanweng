package lj;

import android.graphics.drawable.Drawable;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BindingAdapters.kt */
/* loaded from: classes2.dex */
public final class c extends e7.c<Drawable> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f22503d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f22504e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f22505f;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f22506i;

    public c(TextView textView, boolean z10, int i10, int i11) {
        this.f22503d = textView;
        this.f22504e = z10;
        this.f22505f = i10;
        this.f22506i = i11;
    }

    @Override // e7.h
    public final void d(Object obj, f7.b bVar) {
        Drawable resource = (Drawable) obj;
        Intrinsics.checkNotNullParameter(resource, "resource");
        resource.setBounds(0, 0, this.f22505f, this.f22506i);
        TextView textView = this.f22503d;
        if (this.f22504e) {
            textView.setCompoundDrawables(resource, null, null, null);
        } else {
            textView.setCompoundDrawables(null, null, resource, null);
        }
    }

    @Override // e7.h
    public final void j(Drawable drawable) {
        boolean z10 = this.f22504e;
        TextView textView = this.f22503d;
        if (z10) {
            textView.setCompoundDrawables(null, null, null, null);
        } else {
            textView.setCompoundDrawables(null, null, null, null);
        }
    }
}
