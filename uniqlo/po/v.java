package po;

import android.content.Context;
import com.uniqlo.sg.catalogue.R;
import ij.di;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchSuggestionHeaderItem.kt */
/* loaded from: classes2.dex */
public final class v extends hp.a<di> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final t f27896d;

    /* compiled from: SearchSuggestionHeaderItem.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f27897a;

        static {
            int[] iArr = new int[t.values().length];
            try {
                iArr[t.KEYWORDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[t.CATEGORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[t.FEATURES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f27897a = iArr;
        }
    }

    public v(@NotNull t searchType) {
        Intrinsics.checkNotNullParameter(searchType, "searchType");
        this.f27896d = searchType;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_suggestion_header;
    }

    @Override // hp.a
    public final void w(di diVar, int i10) {
        String str;
        di viewBinding = diVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        Context context = viewBinding.f15082e.getContext();
        int i11 = a.f27897a[this.f27896d.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 == 3) {
                    str = context.getString(R.string.text_search_feature_tab);
                    Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str = context.getString(R.string.text_category);
                Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
            }
        } else {
            str = "";
        }
        viewBinding.C.setText(str);
    }
}
