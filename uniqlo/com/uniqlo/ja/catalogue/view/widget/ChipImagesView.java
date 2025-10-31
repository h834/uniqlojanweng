package com.uniqlo.ja.catalogue.view.widget;

import ac.g;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import lj.m0;
import lj.s0;
import lj.z;
import org.jetbrains.annotations.NotNull;
import zr.p;
import zr.q;

/* compiled from: ChipImagesView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ChipImagesView extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    public int f11111a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11112b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChipImagesView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.view_chip_images, (ViewGroup) this, true);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.V, 0, 0);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f11111a = obtainStyledAttributes.getInteger(2, 0);
        this.f11112b = (int) obtainStyledAttributes.getDimension(0, getResources().getDimension(R.dimen.size_chip_image));
        obtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.google.android.material.imageview.ShapeableImageView[], java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v19, types: [com.google.android.material.imageview.ShapeableImageView, androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView, android.view.View] */
    /* JADX WARN: Type inference failed for: r5v20, types: [kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r5v21, types: [kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r5v23, types: [kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r5v24, types: [java.lang.Object] */
    public static final void a(@NotNull ChipImagesView view, @NotNull List<String> colorChips, Boolean bool, Integer num) {
        boolean z10;
        ArrayList arrayList;
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(colorChips, "colorChips");
        int i12 = 0;
        if (bool != null) {
            z10 = bool.booleanValue();
        } else {
            z10 = false;
        }
        if (num != null) {
            view.getClass();
            view.f11111a = num.intValue();
        }
        List e10 = p.e(new ShapeableImageView[]{view.findViewById(R.id.chip_image1), view.findViewById(R.id.chip_image2), view.findViewById(R.id.chip_image3), view.findViewById(R.id.chip_image4), view.findViewById(R.id.chip_image5), view.findViewById(R.id.chip_image6), view.findViewById(R.id.chip_image7), view.findViewById(R.id.chip_image8)});
        int i13 = view.f11111a;
        if (i13 <= 0) {
            i13 = e10.size();
        }
        int i14 = i13;
        int size = colorChips.size();
        List list = e10;
        ArrayList arrayList2 = new ArrayList(q.i(list));
        int i15 = 0;
        for (Object obj : list) {
            int i16 = i15 + 1;
            if (i15 >= 0) {
                ?? r52 = (ShapeableImageView) obj;
                ViewGroup.LayoutParams layoutParams = r52.getLayoutParams();
                int i17 = view.f11112b;
                layoutParams.width = i17;
                layoutParams.height = i17;
                if (size >= i14 && i15 == e10.size() - 2) {
                    s0.i(r52);
                    r52.setStrokeWidth(0.0f);
                    r52.setPadding(i12, i12, i12, i12);
                    r52.setImageResource(R.drawable.ic_plus_small);
                    ViewGroup.LayoutParams layoutParams2 = r52.getLayoutParams();
                    layoutParams2.width = (int) r52.getResources().getDimension(R.dimen.size_chip_image_small);
                    layoutParams2.height = (int) r52.getResources().getDimension(R.dimen.size_chip_image_small);
                    arrayList = arrayList2;
                    i10 = size;
                    i11 = i14;
                } else if (size > i15 && i15 < i14 - 1) {
                    s0.i(r52);
                    arrayList = arrayList2;
                    i10 = size;
                    i11 = i14;
                    z.d(r52, colorChips.get(i15), null, m0.PRODUCT_LIST_CHIP, null, Integer.valueOf(R.drawable.placeholder_grey_rectangle), false, false, z10, null, 3546);
                    r52 = Unit.f21786a;
                } else {
                    arrayList = arrayList2;
                    i10 = size;
                    i11 = i14;
                    if (i15 >= i11 - 2) {
                        s0.g(r52);
                        r52 = Unit.f21786a;
                    } else {
                        s0.g(r52);
                        r52 = Unit.f21786a;
                    }
                }
                arrayList.add(r52);
                arrayList2 = arrayList;
                i15 = i16;
                i14 = i11;
                size = i10;
                i12 = 0;
            } else {
                p.h();
                throw null;
            }
        }
    }
}
