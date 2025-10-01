package searchfilter


class BandTagLib {

    static namespace = 'band'

    BandService bandService

    def countrySelect = { attrs ->
        out << g.select(value: params.countryFilter, name: 'countryFilter', from: bandService.listDistinctCountry(), onchange:"this.form.submit()", noSelection:['':'All'])
    }

    def genreSelect = { attrs ->
        out << g.select(value: params.genreFilter , name: 'genreFilter', from: Genre.values(), onchange:"this.form.submit()", noSelection:['':'All'])
    }
}