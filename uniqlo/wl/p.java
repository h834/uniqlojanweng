package wl;

import com.fastretailing.data.product.entity.HomeStylingItem;
import com.fastretailing.data.product.entity.HomeStylingListResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeStylingMapper.kt */
/* loaded from: classes2.dex */
public final class p implements w7.x<xl.o, HomeStylingListResult> {
    @Override // w7.x
    public final xl.o a(HomeStylingListResult homeStylingListResult) {
        boolean z10;
        HomeStylingListResult entity = homeStylingListResult;
        Intrinsics.checkNotNullParameter(entity, "entity");
        List<HomeStylingItem> styles = entity.getStyles();
        ArrayList arrayList = new ArrayList(zr.q.i(styles));
        for (HomeStylingItem homeStylingItem : styles) {
            String styleId = homeStylingItem.getStyleId();
            String styleImageUrl = homeStylingItem.getStyleImageUrl();
            if (!kotlin.text.n.p(styleImageUrl, "https:")) {
                if (styleImageUrl.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    styleImageUrl = "https:".concat(styleImageUrl);
                }
            }
            arrayList.add(new xl.n(styleId, styleImageUrl));
        }
        return new xl.o(arrayList);
    }

    @Override // w7.x
    @NotNull
    public final List<xl.o> b(@NotNull List<? extends HomeStylingListResult> list) {
        throw a0.a.p(list, "entities", "The operation is not supported.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        HomeStylingListResult entity = (HomeStylingListResult) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("The operation is not supported.");
    }
}
