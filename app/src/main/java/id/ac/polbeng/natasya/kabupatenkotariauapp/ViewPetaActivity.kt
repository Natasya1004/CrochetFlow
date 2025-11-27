package id.ac.polbeng.natasya.kabupatenkotariauapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.bumptech.glide.request.RequestOptions
import com.github.twocoffeesoneteam.glidetovectoryou.GlideToVectorYou
import id.ac.polbeng.natasya.kabupatenkotariauapp.databinding.ActivityViewPetaBinding

class ViewPetaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityViewPetaBinding

    companion object {
        const val EXTRA_URL_PETA = "extra_url_peta"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityViewPetaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val urlPeta = intent.getStringExtra(EXTRA_URL_PETA)

        val requestBuilder = GlideToVectorYou
            .init()
            .with(this)
            .requestBuilder

        requestBuilder
            .load(urlPeta)
            .transition(DrawableTransitionOptions.withCrossFade())
            .apply(
                RequestOptions()
                    .placeholder(android.R.drawable.ic_menu_gallery)   // FIXED
                    .error(android.R.drawable.ic_menu_report_image)    // FIXED
                    .fitCenter()
            )
            .into(binding.imgItemPhoto)
    }
}
