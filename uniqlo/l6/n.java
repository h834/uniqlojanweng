package l6;

import android.content.res.AssetManager;
import androidx.annotation.NonNull;
import java.io.InputStream;

/* compiled from: StreamAssetPathFetcher.java */
/* loaded from: classes.dex */
public final class n extends b<InputStream> {
    public n(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // l6.d
    @NonNull
    public final Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // l6.b
    public final void d(InputStream inputStream) {
        inputStream.close();
    }

    @Override // l6.b
    public final InputStream f(AssetManager assetManager, String str) {
        return assetManager.open(str);
    }
}
