package vf;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.google.firebase.inappmessaging.display.internal.layout.FiamFrameLayout;
import com.google.firebase.inappmessaging.model.MessageType;
import com.uniqlo.sg.catalogue.R;
import java.util.HashMap;
import uf.n;

/* compiled from: ImageBindingWrapper.java */
/* loaded from: classes2.dex */
public final class f extends c {

    /* renamed from: d, reason: collision with root package name */
    public FiamFrameLayout f33409d;

    /* renamed from: e, reason: collision with root package name */
    public ViewGroup f33410e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f33411f;

    /* renamed from: g, reason: collision with root package name */
    public Button f33412g;

    public f(n nVar, LayoutInflater layoutInflater, eg.i iVar) {
        super(nVar, layoutInflater, iVar);
    }

    @Override // vf.c
    @NonNull
    public final View b() {
        return this.f33410e;
    }

    @Override // vf.c
    @NonNull
    public final ImageView d() {
        return this.f33411f;
    }

    @Override // vf.c
    @NonNull
    public final ViewGroup e() {
        return this.f33409d;
    }

    @Override // vf.c
    public final ViewTreeObserver.OnGlobalLayoutListener f(HashMap hashMap, sf.b bVar) {
        int i10;
        View inflate = this.f33394c.inflate(R.layout.image, (ViewGroup) null);
        this.f33409d = (FiamFrameLayout) inflate.findViewById(R.id.image_root);
        this.f33410e = (ViewGroup) inflate.findViewById(R.id.image_content_root);
        this.f33411f = (ImageView) inflate.findViewById(R.id.image_view);
        this.f33412g = (Button) inflate.findViewById(R.id.collapse_button);
        ImageView imageView = this.f33411f;
        n nVar = this.f33393b;
        imageView.setMaxHeight(nVar.a());
        this.f33411f.setMaxWidth(nVar.b());
        eg.i iVar = this.f33392a;
        if (iVar.f12937a.equals(MessageType.IMAGE_ONLY)) {
            eg.h hVar = (eg.h) iVar;
            ImageView imageView2 = this.f33411f;
            eg.g gVar = hVar.f12935d;
            if (gVar != null && !TextUtils.isEmpty(gVar.f12933a)) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            imageView2.setVisibility(i10);
            this.f33411f.setOnClickListener((View.OnClickListener) hashMap.get(hVar.f12936e));
        }
        this.f33409d.setDismissListener(bVar);
        this.f33412g.setOnClickListener(bVar);
        return null;
    }
}
