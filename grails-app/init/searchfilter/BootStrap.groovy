package searchfilter

class BootStrap {

    BandService bandService

    def init = { servletContext ->
        if(!bandService.count()) {
            bandService.save 'Grateful Dead', 'United States', Genre.JAM_BAND
            bandService.save 'King Crimson', 'United Kingdom', Genre.PROGRESSIVE_ROCK
            bandService.save 'Motorhead', 'United Kingdom', Genre.HEAVY_METAL
            bandService.save 'Black Sabbath', 'United Kingdom', Genre.HEAVY_METAL
            bandService.save 'Metallica', 'United States', Genre.HEAVY_METAL
            bandService.save 'Stevie Ray Vaughan', 'United States', Genre.BLUES
            bandService.save 'John Mayall', 'United Kingdom', Genre.BLUES
        }
    }

    def destroy = {
    }
}